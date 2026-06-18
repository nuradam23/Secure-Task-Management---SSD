INSERT INTO users (username, email, password, role, enabled, created_at)
VALUES (
           'admin',
           'admin@example.com',
           '$2a$12$1xE3pS9mOWyVZiJe7TW0lOXSFRiHYD.WcMz2fjbWBYdMnO9ZqTxoW',
           'ROLE_ADMIN',
           true,
           CURRENT_TIMESTAMP
       );