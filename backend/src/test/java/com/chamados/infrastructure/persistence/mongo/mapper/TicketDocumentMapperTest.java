package com.chamados.infrastructure.persistence.mongo.mapper;

import com.chamados.domain.comment.Comment;
import com.chamados.domain.ticket.Ticket;
import com.chamados.domain.ticket.TicketCategory;
import com.chamados.domain.ticket.TicketPriority;
import com.chamados.domain.ticket.TicketStatus;
import com.chamados.domain.user.UserRole;
import com.chamados.infrastructure.persistence.mongo.document.TicketDocument;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class TicketDocumentMapperTest {

    @Test
    void roundTripsAllFieldsIncludingComments() {
        Ticket original = Ticket.open("Rede lenta no setor financeiro", "Internet caindo direto",
                TicketPriority.URGENT, TicketCategory.NETWORK, "requester-1", null);
        original.addComment(Comment.userMessage("tech-1", UserRole.TECHNICIAN, "Estamos verificando"));
        original.addComment(Comment.systemEvent("Status alterado de Aberto para Em Andamento"));

        TicketDocument document = TicketDocumentMapper.toDocument(original);
        Ticket restored = TicketDocumentMapper.toDomain(document);

        assertThat(restored.id()).isEqualTo(original.id());
        assertThat(restored.title()).isEqualTo(original.title());
        assertThat(restored.description()).isEqualTo(original.description());
        assertThat(restored.status()).isEqualTo(TicketStatus.OPEN);
        assertThat(restored.priority()).isEqualTo(original.priority());
        assertThat(restored.category()).isEqualTo(original.category());
        assertThat(restored.requesterId()).isEqualTo(original.requesterId());
        assertThat(restored.comments()).hasSize(2);
        assertThat(restored.comments().get(0).text()).isEqualTo("Estamos verificando");
        assertThat(restored.comments().get(1).type().name()).isEqualTo("SYSTEM_EVENT");
    }
}
