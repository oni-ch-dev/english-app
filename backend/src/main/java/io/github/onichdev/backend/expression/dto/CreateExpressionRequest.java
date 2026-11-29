package io.github.onichdev.backend.expression.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateExpressionRequest(
    @NotBlank @Size(max = 500) String text,
    @NotBlank @Size(max = 1000) String definition,
    @Size(max = 1000) String example
) {}
