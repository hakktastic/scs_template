-- liquibase formatted sql

-- changeset hakktastic:0.0.1-1
CREATE SEQUENCE  IF NOT EXISTS module_one_entity_seq START WITH 1 INCREMENT BY 50;

-- changeset hakktastic:0.0.1-2
CREATE TABLE module_one_entity (id BIGINT NOT NULL, test_column VARCHAR(255), CONSTRAINT pk_module_one_entity PRIMARY KEY (id));