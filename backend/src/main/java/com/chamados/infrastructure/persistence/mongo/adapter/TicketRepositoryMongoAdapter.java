package com.chamados.infrastructure.persistence.mongo.adapter;

import com.chamados.domain.ticket.Ticket;
import com.chamados.domain.ticket.TicketId;
import com.chamados.domain.ticket.TicketRepository;
import com.chamados.domain.ticket.TicketStatus;
import com.chamados.infrastructure.persistence.mongo.document.TicketDocument;
import com.chamados.infrastructure.persistence.mongo.mapper.TicketDocumentMapper;
import com.chamados.infrastructure.persistence.mongo.springdata.TicketMongoRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class TicketRepositoryMongoAdapter implements TicketRepository {

    private final TicketMongoRepository mongoRepository;

    public TicketRepositoryMongoAdapter(TicketMongoRepository mongoRepository) {
        this.mongoRepository = mongoRepository;
    }

    @Override
    public Ticket save(Ticket ticket) {
        TicketDocument saved = mongoRepository.save(TicketDocumentMapper.toDocument(ticket));
        return TicketDocumentMapper.toDomain(saved);
    }

    @Override
    public Optional<Ticket> findById(TicketId id) {
        return mongoRepository.findById(id.value()).map(TicketDocumentMapper::toDomain);
    }

    @Override
    public List<Ticket> findAll() {
        return mongoRepository.findAll().stream().map(TicketDocumentMapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public List<Ticket> findByRequesterId(String requesterId) {
        return mongoRepository.findByRequesterId(requesterId).stream()
                .map(TicketDocumentMapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public List<Ticket> findByAssigneeId(String assigneeId) {
        return mongoRepository.findByAssigneeId(assigneeId).stream()
                .map(TicketDocumentMapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public List<Ticket> findByStatus(TicketStatus status) {
        return mongoRepository.findByStatus(status.name()).stream()
                .map(TicketDocumentMapper::toDomain).collect(Collectors.toList());
    }
}
