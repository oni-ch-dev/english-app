package io.github.onichdev.backend.diary;

import java.util.List;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "app.corrector.provider", havingValue = "fake", matchIfMissing = true) 
public class FakeDiaryCorrector implements DiaryCorrector {
    @Override
    public CorrectionResult correct(String diaryText) {
        return new CorrectionResult(
            diaryText, // return the original text as corrected text for the fake corrector
            List.of(
                new Correction(
                    ErrorType.PREPOSITION,
                    "log in the console",
                    "log in to the console",
                    "I usually log in the console.",
                    "Use \"log in to\" before the place you sign in to."
                )
            )
        );
    }
    
}
