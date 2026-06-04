CREATE DATABASE government_db;

CREATE TABLE government_employee (
                                     id BIGSERIAL PRIMARY KEY,
                                     aadhaar VARCHAR(12) UNIQUE,
                                     pan VARCHAR(10) UNIQUE,
                                     name VARCHAR(100),
                                     department VARCHAR(100),
                                     status VARCHAR(20)
);

CREATE TABLE pension_record (
                                id BIGSERIAL PRIMARY KEY,
                                aadhaar VARCHAR(12),
                                pan VARCHAR(10),
                                pension_type VARCHAR(50),
                                amount NUMERIC(10,2),
                                status VARCHAR(20)
);

INSERT INTO government_employee
(aadhaar, pan, name, department, status)
VALUES
    ('123456789012', 'ABCDE1234F', 'Ravi Kumar', 'Railway', 'ACTIVE');

INSERT INTO pension_record
(aadhaar, pan, pension_type, amount, status)
VALUES
    ('123456789012', 'ABCDE1234F', 'Retirement', 25000, 'ACTIVE');

