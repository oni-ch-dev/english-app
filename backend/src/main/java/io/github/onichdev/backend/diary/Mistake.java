package io.github.onichdev.backend.diary;

import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;

import io.github.onichdev.backend.expression.Expression;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "mistakes")
public class Mistake {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "submission_id")
    private Submission submission;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ErrorType errorType;

    @Column(nullable = false, columnDefinition = "text")
    private String original;

    @Column(nullable = false, columnDefinition = "text")
    private String corrected;

    @Column(nullable = false, columnDefinition = "text")
    private String sentence;

    @Column(nullable = false, columnDefinition = "text")
    private String reason;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "expression_id")
    private Expression expression;

    private Instant savedAt;

    @CreationTimestamp
    private Instant createdAt;

    protected Mistake() {}

    public Mistake(Submission submission, ErrorType errorType, String original, String corrected, String sentence, String reason) {
        this.submission = submission;
        this.errorType = errorType;
        this.original = original;
        this.corrected = corrected;
        this.sentence = sentence;
        this.reason = reason;
    }

    public void markSaved(Expression expression){
        this.expression = expression;
        this.savedAt = Instant.now();
    }

    public boolean isSaved() { return expression != null;}

    public Long getId() { return id; }
    public Submission getSubmission() { return submission; }
    public ErrorType getErrorType() { return errorType; }
    public String getOriginal() { return original; }
    public String getCorrected() { return corrected; }
    public String getSentence() { return sentence; }
    public String getReason() { return reason; }
}