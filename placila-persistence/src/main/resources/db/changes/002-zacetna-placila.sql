--liquibase formatted sql

--changeset matic:2 context:dev,test
INSERT INTO placilo (id, narocilo_id, znesek, valuta, status, transakcija_id) VALUES
    ('p-3', 'n-3', 10.00, 'EUR', 'USPESNO', 'tx-0003'),
    ('p-4', 'n-4', 28.50, 'EUR', 'USPESNO', 'tx-0004'),
    ('p-5', 'n-5',  9.50, 'EUR', 'USPESNO', 'tx-0005'),
    ('p-6', 'n-6', 24.00, 'EUR', 'USPESNO', 'tx-0006');
--rollback DELETE FROM placilo WHERE id IN ('p-3', 'p-4', 'p-5', 'p-6');