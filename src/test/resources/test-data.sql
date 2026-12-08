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

INSERT INTO app_users (id, email, password)
VALUES (
    1,
    'test@test.pl',
    'pass'
);

INSERT INTO app_users (id, email, password)
VALUES (
    2,
    'test2@test.pl',
    'pass'
);

INSERT INTO app_users (id, email, password)
VALUES (
    3,
    'test3@test.pl',
    'pass'
);

ALTER TABLE election ALTER COLUMN id RESTART WITH 3;