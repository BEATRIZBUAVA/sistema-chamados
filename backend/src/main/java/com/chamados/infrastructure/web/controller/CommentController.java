package com.chamados.infrastructure.web.controller;

import com.chamados.application.comment.CommentService;
import com.chamados.application.user.UserService;
import com.chamados.domain.ticket.Ticket;
import com.chamados.domain.ticket.TicketId;
import com.chamados.domain.user.User;
import com.chamados.infrastructure.web.dto.request.AddCommentRequest;
import com.chamados.infrastructure.web.dto.response.TicketResponse;
import com.chamados.infrastructure.web.mapper.TicketWebMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tickets/{ticketId}/comments")
public class CommentController {

    private final CommentService commentService;
    private final UserService userService;

    public CommentController(CommentService commentService, UserService userService) {
        this.commentService = commentService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<TicketResponse> addComment(@PathVariable String ticketId,
                                                      @Valid @RequestBody AddCommentRequest request,
                                                      Authentication authentication) {
        User author = userService.getById(authentication.getName());
        Ticket ticket = commentService.addComment(TicketId.of(ticketId), author, request.text());
        String requesterName = userService.getById(ticket.requesterId()).name();
        String assigneeName = ticket.assigneeId() != null ? userService.getById(ticket.assigneeId()).name() : null;
        return ResponseEntity.ok(TicketWebMapper.toResponse(ticket, requesterName, assigneeName));
    }
}
