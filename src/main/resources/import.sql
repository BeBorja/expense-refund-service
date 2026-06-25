INSERT INTO users (id, username, full_name, role) VALUES (1, 'marco_dip', 'Marco Rossi', 'EMPLOYEE');
INSERT INTO users (id, username, full_name, role) VALUES (2, 'luigi_man', 'Luigi Bianchi', 'MANAGER');

-- Se usi GenerationType.IDENTITY, questo dice a H2 di far partire i prossimi ID da 3
ALTER TABLE users ALTER COLUMN id RESTART WITH 3;