package com.chamados.infrastructure.persistence.mongo.springdata;

import com.chamados.infrastructure.persistence.mongo.document.TicketDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TicketMongoRepository extends MongoRepository<TicketDocument, String> {

    List<TicketDocument> findByRequesterId(String requesterId);

    List<TicketDocument> findByAssigneeId(String assigneeId);

    List<TicketDocument> findByStatus(String status);
}
