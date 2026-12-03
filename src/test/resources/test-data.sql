INSERT INTO election (id, title, start_date, end_date, election_status)
VALUES (
    1,
    'Test Election',
    '2026-10-01 10:00:00',
    '2026-10-10 20:00:00',
    'OPENED'
);

INSERT INTO election (id, title, start_date, end_date, election_status)
VALUES (
    2,
    'Test Election2',
    '2026-10-01 10:00:00',
    '2026-10-10 20:00:00',
    'OPENED'
);

ALTER TABLE election ALTER COLUMN id RESTART WITH 3;