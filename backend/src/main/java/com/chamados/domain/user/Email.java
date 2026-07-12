package com.chamados.domain.user;

import com.chamados.domain.shared.DomainException;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Value object guaranteeing an Email is always well-formed wherever it exists in the domain -
 * callers never need to re-validate it.
 */
public final class Email {

    private static final Pattern PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    private final String value;

    private Email(String value) {
        this.value = value;
    }

    public static Email of(String rawValue) {
        if (rawValue == null || rawValue.isBlank()) {
            throw new DomainException("Email nao pode ser vazio");
        }
        String normalized = rawValue.trim().toLowerCase();
        if (!PATTERN.matcher(normalized).matches()) {
            throw new DomainException("Email invalido: " + rawValue);
        }
        return new Email(normalized);
    }

    public String value() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Email email)) return false;
        return value.equals(email.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return value;
    }
}
