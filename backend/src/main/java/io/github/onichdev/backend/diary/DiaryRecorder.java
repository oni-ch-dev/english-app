package io.github.onichdev.backend.diary;

import java.util.List;

import org.springframework.stereotype.Component;

import io.github.onichdev.backend.diary.dto.DiaryResponse;
import io.github.onichdev.backend.diary.dto.MistakeResponse;
import jakarta.transaction.Transactional;

@Component
public class DiaryRecorder {
    private final SubmissionRepository submissionRepository;
    private final MistakeRepository mistakeRepository;

    public DiaryRecorder(SubmissionRepository submissionRepository, MistakeRepository mistakeRepository) {
        this.submissionRepository = submissionRepository;
        this.mistakeRepository = mistakeRepository;
    }

    @Transactional
    public DiaryResponse record(String text, CorrectionResult result){
        Submission submission = submissionRepository.save(new Submission(text, result.correctedText(), countWords(text)));

        List<Mistake> mistakes = result.corrections().stream()
                .map(c -> new Mistake(submission, c.type(), c.original(),
                    c.corrected(), c.sentence(), c.reason()))
                .toList();

        mistakeRepository.saveAll(mistakes);

        return new DiaryResponse(submission.getId(), text, result.correctedText(),
                mistakes.stream().map(MistakeResponse::from).toList());
    }

    private int countWords(String text) {
        String trimmed = text.trim();
        return trimmed.isEmpty() ? 0 : trimmed.split("\\s+").length;
    }
}
