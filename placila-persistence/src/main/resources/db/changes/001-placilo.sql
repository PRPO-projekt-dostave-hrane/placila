--liquibase formatted sql

--changeset matic:1
CREATE TABLE placilo (
    id              VARCHAR(64)   PRIMARY KEY,
    narocilo_id     VARCHAR(64)   NOT NULL,
    znesek          NUMERIC(10,2) NOT NULL,
    valuta          VARCHAR(3)    NOT NULL,
    status          VARCHAR(20)   NOT NULL,
    transakcija_id  VARCHAR(64)   NOT NULL,
    idempotency_key UUID          UNIQUE
);
--rollback DROP TABLE placilo;