-- Dev Administrator: admin / 12345

INSERT INTO users (id, username, email, password, enabled)
VALUES (1,
        'admin',
        'admin@eventmanager.com',
        '$2a$12$XvDO6f35SwCuoPZGKhI7cuZYd3eky41w.5tJqcQ34RCrpxXlCJ136',
        TRUE);

INSERT INTO user_roles (user_id, role_id)
VALUES (1, 1),
       (1, 2);
