package io.github.onichdev.backend.diary.dto;

import java.util.List;

public record DiaryResponse(
    Long id, String originalText, String correctedText,
    List<MistakeResponse> mistakes
) {}
