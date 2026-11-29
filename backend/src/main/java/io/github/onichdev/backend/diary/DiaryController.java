package io.github.onichdev.backend.diary;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.onichdev.backend.diary.dto.CreateDiaryRequest;
import io.github.onichdev.backend.diary.dto.DiaryResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping ("/diaries")
public class DiaryController {
    private final DiaryService diaryService;

    public DiaryController(DiaryService diaryService){
        this.diaryService = diaryService;
    }

    @PostMapping
    public ResponseEntity<DiaryResponse> submitDiary(@Valid @RequestBody CreateDiaryRequest request){
        DiaryResponse response = diaryService.sumbit(request.text());
        return ResponseEntity.created(URI.create("/diaries/" + response.id())).body(response);
    }
}
