package com.chamados.infrastructure.persistence.mongo.mapper;

import com.chamados.domain.user.Email;
import com.chamados.domain.user.Password;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRole;
import com.chamados.infrastructure.persistence.mongo.document.UserDocument;

public final class UserDocumentMapper {

    private UserDocumentMapper() {
    }

    public static UserDocument toDocument(User user) {
        return new UserDocument(
                user.id(),
                user.name(),
                user.email().value(),
                user.password().hash(),
                user.role().name(),
                user.createdAt()
        );
    }

    public static User toDomain(UserDocument document) {
        return User.rehydrate(
                document.getId(),
                document.getName(),
                Email.of(document.getEmail()),
                Password.fromHash(document.getPasswordHash()),
                UserRole.valueOf(document.getRole()),
                document.getCreatedAt()
        );
    }
}
