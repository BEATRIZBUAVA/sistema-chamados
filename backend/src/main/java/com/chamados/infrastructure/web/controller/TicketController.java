package com.chamados.infrastructure.web.controller;

import com.chamados.application.ticket.TicketServiceImpl;
import com.chamados.application.user.UserService;
import com.chamados.domain.ticket.Ticket;
import com.chamados.domain.ticket.TicketId;
import com.chamados.domain.ticket.state.TicketPermissionDeniedException;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRole;
import com.chamados.infrastructure.web.dto.request.AssignTicketRequest;
import com.chamados.infrastructure.web.dto.request.CreateTicketRequest;
import com.chamados.infrastructure.web.dto.response.TicketResponse;
import com.chamados.infrastructure.web.mapper.TicketWebMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    private final TicketServiceImpl ticketService;
    private final UserService userService;

    public TicketController(TicketServiceImpl ticketService, UserService userService) {
        this.ticketService = ticketService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<TicketResponse>> list(Authentication authentication) {
        User actor = currentUser(authentication);
        List<Ticket> tickets = actor.role() == UserRole.CLIENT
                ? ticketService.listByRequester(actor.id())
                : ticketService.listAll();
        return ResponseEntity.ok(tickets.stream().map(this::toResponse).collect(Collectors.toList()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketResponse> get(@PathVariable String id, Authentication authentication) {
        User actor = currentUser(authentication);
        Ticket ticket = ticketService.getById(TicketId.of(id));
        assertCanView(actor, ticket);
        return ResponseEntity.ok(toResponse(ticket));
    }

    @PostMapping
    public ResponseEntity<TicketResponse> create(@Valid @RequestBody CreateTicketRequest request, Authentication authentication) {
        User actor = currentUser(authentication);
        Ticket ticket = ticketService.create(request.title(), request.description(), request.priority(),
                request.category(), actor.id());
        return ResponseEntity.ok(toResponse(ticket));
    }

    @PatchMapping("/{id}/start")
    public ResponseEntity<TicketResponse> start(@PathVariable String id, Authentication authentication) {
        Ticket ticket = ticketService.start(TicketId.of(id), currentUser(authentication));
        return ResponseEntity.ok(toResponse(ticket));
    }

    @PatchMapping("/{id}/resolve")
    public ResponseEntity<TicketResponse> resolve(@PathVariable String id, Authentication authentication) {
        Ticket ticket = ticketService.resolve(TicketId.of(id), currentUser(authentication));
        return ResponseEntity.ok(toResponse(ticket));
    }

    @PatchMapping("/{id}/reopen")
    public ResponseEntity<TicketResponse> reopen(@PathVariable String id, Authentication authentication) {
        Ticket ticket = ticketService.reopen(TicketId.of(id), currentUser(authentication));
        return ResponseEntity.ok(toResponse(ticket));
    }

    @PatchMapping("/{id}/close")
    public ResponseEntity<TicketResponse> close(@PathVariable String id, Authentication authentication) {
        Ticket ticket = ticketService.close(TicketId.of(id), currentUser(authentication));
        return ResponseEntity.ok(toResponse(ticket));
    }

    @PatchMapping("/{id}/assign")
    @PreAuthorize("hasAnyRole('ADMIN','TECHNICIAN')")
    public ResponseEntity<TicketResponse> assign(@PathVariable String id, @Valid @RequestBody AssignTicketRequest request) {
        Ticket ticket = ticketService.assign(TicketId.of(id), request.technicianId());
        return ResponseEntity.ok(toResponse(ticket));
    }

    private User currentUser(Authentication authentication) {
        return userService.getById(authentication.getName());
    }

    private TicketResponse toResponse(Ticket ticket) {
        String requesterName = userService.getById(ticket.requesterId()).name();
        String assigneeName = ticket.assigneeId() != null ? userService.getById(ticket.assigneeId()).name() : null;
        return TicketWebMapper.toResponse(ticket, requesterName, assigneeName);
    }

    private void assertCanView(User actor, Ticket ticket) {
        if (actor.role() == UserRole.CLIENT && !ticket.requesterId().equals(actor.id())) {
            throw new TicketPermissionDeniedException("visualizar chamado de outro usuario");
        }
    }
}
