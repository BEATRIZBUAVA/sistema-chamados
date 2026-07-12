package com.chamados.infrastructure.persistence.mongo.mapper;

import com.chamados.domain.user.Email;
import com.chamados.domain.user.Password;
import com.chamados.domain.user.User;
import com.chamados.domain.user.UserRole;
import com.chamados.infrastructure.persistence.mongo.document.UserDocument;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class UserDocumentMapperTest {

    @Test
    void roundTripsAllFields() {
        User original = User.register("Ana Souza", Email.of("ana@example.com"), Password.fromHash("hashed-value"), UserRole.TECHNICIAN);

        UserDocument document = UserDocumentMapper.toDocument(original);
        User restored = UserDocumentMapper.toDomain(document);

        assertThat(restored.name()).isEqualTo(original.name());
        assertThat(restored.email()).isEqualTo(original.email());
        assertThat(restored.password().hash()).isEqualTo(original.password().hash());
        assertThat(restored.role()).isEqualTo(original.role());
    }
}
