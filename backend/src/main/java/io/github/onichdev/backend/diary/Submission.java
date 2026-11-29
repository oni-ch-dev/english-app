package io.github.onichdev.backend.diary;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "submissions")
public class Submission {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "text")
    private String originalText;

    @Column(nullable = false, columnDefinition = "text")
    private String correctedText;

    private int wordCount;

    @CreationTimestamp 
    private Instant createdAt;

    protected Submission() {}

    public Submission(String originalText, String correctedText, int wordCount){
        this.originalText = originalText;
        this.correctedText = correctedText;
        this.wordCount = wordCount;
    }

    public Long getId() { return id; }
    public String getOriginalText() { return originalText; }
    public String getCorrectedText() { return correctedText; }
}