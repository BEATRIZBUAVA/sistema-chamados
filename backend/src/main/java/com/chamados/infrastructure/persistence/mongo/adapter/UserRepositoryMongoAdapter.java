package com.chamados.infrastructure.persistence.mongo.adapter;

import com.chamados.domain.user.Email;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRepository;
import com.chamados.domain.user.UserRole;
import com.chamados.infrastructure.persistence.mongo.document.UserDocument;
import com.chamados.infrastructure.persistence.mongo.mapper.UserDocumentMapper;
import com.chamados.infrastructure.persistence.mongo.springdata.UserMongoRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class UserRepositoryMongoAdapter implements UserRepository {

    private final UserMongoRepository mongoRepository;

    public UserRepositoryMongoAdapter(UserMongoRepository mongoRepository) {
        this.mongoRepository = mongoRepository;
    }

    @Override
    public User save(User user) {
        UserDocument saved = mongoRepository.save(UserDocumentMapper.toDocument(user));
        return UserDocumentMapper.toDomain(saved);
    }

    @Override
    public Optional<User> findById(String id) {
        return mongoRepository.findById(id).map(UserDocumentMapper::toDomain);
    }

    @Override
    public Optional<User> findByEmail(Email email) {
        return mongoRepository.findByEmail(email.value()).map(UserDocumentMapper::toDomain);
    }

    @Override
    public boolean existsByEmail(Email email) {
        return mongoRepository.existsByEmail(email.value());
    }

    @Override
    public List<User> findByRole(UserRole role) {
        return mongoRepository.findByRole(role.name()).stream()
                .map(UserDocumentMapper::toDomain).collect(Collectors.toList());
    }
}
