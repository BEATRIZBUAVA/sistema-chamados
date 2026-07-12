package com.chamados.infrastructure.persistence.mongo.springdata;

import com.chamados.infrastructure.persistence.mongo.document.UserDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface UserMongoRepository extends MongoRepository<UserDocument, String> {

    Optional<UserDocument> findByEmail(String email);

    boolean existsByEmail(String email);

    List<UserDocument> findByRole(String role);
}
