package com.chamados.application.ticket;

import com.chamados.application.event.TicketEventPublisher;
import com.chamados.domain.shared.DomainException;
import com.chamados.domain.sla.SlaPolicy;
import com.chamados.domain.ticket.Ticket;
import com.chamados.domain.ticket.TicketCategory;
import com.chamados.domain.ticket.TicketId;
import com.chamados.domain.ticket.TicketPriority;
import com.chamados.domain.ticket.TicketRepository;
import com.chamados.domain.ticket.state.TicketPermissionDeniedException;
import com.chamados.domain.user.Email;
import com.chamados.domain.user.Password;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Duration;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TicketServiceImplTest {

    @Mock
    private TicketRepository ticketRepository;

    @Mock
    private TicketEventPublisher eventPublisher;

    @Mock
    private SlaPolicy slaPolicy;

    private TicketServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new TicketServiceImpl(ticketRepository, eventPublisher, slaPolicy);
        lenient().when(ticketRepository.save(any(Ticket.class))).thenAnswer(invocation -> invocation.getArgument(0));
    }

    private User userWithRole(UserRole role) {
        return User.register("Someone", Email.of("someone@example.com"), Password.fromHash("hash"), role);
    }

    @Test
    void createUsesSlaPolicyAndPublishesCreatedEvent() {
        when(slaPolicy.resolutionDeadline(TicketPriority.HIGH)).thenReturn(Duration.ofHours(24));

        Ticket ticket = service.create("Rede instavel", "Conexao caindo", TicketPriority.HIGH,
                TicketCategory.NETWORK, "requester-1");

        assertThat(ticket.dueDate()).isNotNull();
        verify(ticketRepository).save(any(Ticket.class));
        verify(eventPublisher).publishAll(anyList());
    }

    @Test
    void startTransitionsAndPersistsWhenActorIsAllowed() {
        Ticket ticket = Ticket.open("Impressora quebrada", "Nao liga", TicketPriority.MEDIUM,
                TicketCategory.HARDWARE, "requester-1", null);
        TicketId id = ticket.id();
        when(ticketRepository.findById(id)).thenReturn(Optional.of(ticket));

        service.start(id, userWithRole(UserRole.TECHNICIAN));

        ArgumentCaptor<Ticket> captor = ArgumentCaptor.forClass(Ticket.class);
        verify(ticketRepository).save(captor.capture());
        assertThat(captor.getValue().status().name()).isEqualTo("IN_PROGRESS");
        verify(eventPublisher).publishAll(anyList());
    }

    @Test
    void startPropagatesPermissionDeniedForClient() {
        Ticket ticket = Ticket.open("Impressora quebrada", "Nao liga", TicketPriority.MEDIUM,
                TicketCategory.HARDWARE, "requester-1", null);
        when(ticketRepository.findById(ticket.id())).thenReturn(Optional.of(ticket));

        assertThatThrownBy(() -> service.start(ticket.id(), userWithRole(UserRole.CLIENT)))
                .isInstanceOf(TicketPermissionDeniedException.class);

        verify(ticketRepository, never()).save(any());
        verify(eventPublisher, never()).publishAll(anyList());
    }

    @Test
    void getByIdThrowsWhenTicketDoesNotExist() {
        TicketId id = TicketId.generate();
        when(ticketRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getById(id)).isInstanceOf(DomainException.class);
    }
}
