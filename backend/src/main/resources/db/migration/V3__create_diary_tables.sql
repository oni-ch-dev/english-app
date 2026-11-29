CREATE TABLE submissions (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    original_text   TEXT NOT NULL CHECK(char_length(original_text) <= 2000),
    corrected_text  TEXT NOT NULL,
    word_count      INTEGER NOT NULL,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE mistakes (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    submission_id   BIGINT NOT NULL REFERENCES submissions(id) ON DELETE CASCADE,
    error_type      VARCHAR(20) NOT NULL CHECK (error_type IN 
    ('ARTICLE', 'PREPOSITION', 'NOUN_NUMBER', 'TENSE', 'VERB_FORM', 'WORD_CHOICE', 'WORD_ORDER', 'OTHER')),
    original        TEXT NOT NULL,
    corrected       TEXT NOT NULL,
    sentence        TEXT NOT NULL,
    reason          TEXT NOT NULL,
    expression_id   BIGINT UNIQUE REFERENCES expressions(id) ON DELETE SET NULL,
    saved_at        TIMESTAMPTZ,
    created_at      TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_mistakes_submission_id ON mistakes (submission_id);