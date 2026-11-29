ALTER TABLE expressions ALTER COLUMN definition SET NOT NULL;

ALTER TABLE expressions
    ADD CONSTRAINT chk_expressions_definition_length CHECK (char_length(definition) <= 1000),
    ADD CONSTRAINT chk_expressions_example_length CHECK (char_length(example) <= 1000);