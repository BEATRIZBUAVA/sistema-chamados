package com.chamados.domain.user;

import com.chamados.domain.shared.DomainException;

/**
 * Value object wrapping an already-hashed password. It never touches raw plaintext or knows
 * how hashing works - encoding/matching is delegated to a PasswordEncoderPort in the
 * application layer, keeping the hashing algorithm a swappable infrastructure detail.
 */
public final class Password {

    private final String hash;

    private Password(String hash) {
        this.hash = hash;
    }

    public static Password fromHash(String hash) {
        if (hash == null || hash.isBlank()) {
            throw new DomainException("Hash de senha nao pode ser vazio");
        }
        return new Password(hash);
    }

    public String hash() {
        return hash;
    }
}
