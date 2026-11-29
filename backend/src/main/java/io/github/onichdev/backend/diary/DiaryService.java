package io.github.onichdev.backend.diary;

import org.springframework.stereotype.Service;

import io.github.onichdev.backend.diary.dto.DiaryResponse;

@Service
public class DiaryService {
    private final DiaryCorrector corrector;
    private final DiaryRecorder recorder;

    public DiaryService(DiaryCorrector corrector, DiaryRecorder recorder){
        this.corrector = corrector;
        this.recorder = recorder;
    }

    public DiaryResponse sumbit(String text){
        CorrectionResult result = corrector.correct(text);
        return recorder.record(text, result);
    }
}
