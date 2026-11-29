package io.github.onichdev.backend.diary;

import java.util.List;

public record CorrectionResult(String correctedText, List<Correction> corrections) {}
