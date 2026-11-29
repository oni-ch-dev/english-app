package io.github.onichdev.backend.diary.dto;

import io.github.onichdev.backend.diary.ErrorType;
import io.github.onichdev.backend.diary.Mistake;

public record MistakeResponse(
    Long id, ErrorType type, String original, String corrected,
    String sentence, String reason, boolean saved
) {
    public static MistakeResponse from(Mistake m){
        return new MistakeResponse(m.getId(), m.getErrorType(), m.getOriginal(),
                m.getCorrected(), m.getSentence(), m.getReason(), m.isSaved());
    }
}
