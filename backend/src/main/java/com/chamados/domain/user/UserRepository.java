package com.chamados.domain.user;

import java.util.List;
import java.util.Optional;

/**
 * Port for User persistence. Domain and application code depend only on this interface,
 * never on Spring Data or Mongo directly - see infrastructure.persistence.mongo.adapter for
 * the concrete adapter.
 */
public interface UserRepository {

    User save(User user);

    Optional<User> findById(String id);

    Optional<User> findByEmail(Email email);

    boolean existsByEmail(Email email);

    List<User> findByRole(UserRole role);
}
