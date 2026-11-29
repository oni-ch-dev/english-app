package io.github.onichdev.backend.diary;

public record Correction(ErrorType type, String original, String corrected, String sentence, String reason) {}
