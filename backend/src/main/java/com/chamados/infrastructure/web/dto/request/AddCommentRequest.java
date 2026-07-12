package com.chamados.infrastructure.web.dto.request;

import jakarta.validation.constraints.NotBlank;

public record AddCommentRequest(@NotBlank String text) {
}
