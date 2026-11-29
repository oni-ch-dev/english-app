package io.github.onichdev.backend.diary.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateDiaryRequest(
    @NotBlank @Size(max = 2000) String text
) {}
