ALTER TABLE patient ADD COLUMN document_number VARCHAR(30) NOT NULL;

ALTER TABLE patient ADD CONSTRAINT uq_document_number_patient UNIQUE (document_number);