INSERT INTO workshop_types (type) VALUES ('Carpintería');
INSERT INTO workshop_types (type) VALUES ('Cerámica');
INSERT INTO workshop_types (type) VALUES ('Pintura');
INSERT INTO workshop_types (type) VALUES ('Fotografía');
INSERT INTO workshop_types (type) VALUES ('Costura');
INSERT INTO workshop_types (type) VALUES ('Deportivo');

INSERT INTO emailbodies (subject, text, type) VALUES
    ('Bienvenido al sistema', 'Tu cuenta ha sido creada exitosamente.', 'CREADO');

INSERT INTO emailbodies (subject, text, type) VALUES
    ('Cambio de contraseña', 'Si usted solicito cambio de contraseña clickee en el boton, de lo contrario ignore este correo.', 'CAMBIOCONTRA');

INSERT INTO emailbodies (subject, text, type) VALUES
    ('Cuenta eliminada', 'Tu cuenta ha sido eliminada del sistema.', 'ELIMINADO');

INSERT INTO email_count (total_emails, total_new_accounts, total_del_accounts, total_change_passwords)
VALUES (11, 6, 3, 2);

-- Taller 1
INSERT INTO workshops (
    name, description, max_capacity, enrolled_count, start_date, end_date,
    status, created_by_employee_id, created_at, deactivated_at, price, workshop_type_id, picture_id
) VALUES (
             'Taller de Carpintería Básica', 'Aprendé a trabajar con madera desde cero', 20, 3,
             '2025-06-01', '2025-07-01', 1, 101, '2025-05-15 10:00:09', NULL, 5000.0, 1, NULL
         );

-- Taller 2
INSERT INTO workshops (
    name, description, max_capacity, enrolled_count, start_date, end_date,
    status, created_by_employee_id, created_at, deactivated_at, price, workshop_type_id, picture_id
) VALUES (
             'Curso de Cerámica', 'Modelado y horneado de piezas de cerámica', 15, 2,
             '2025-06-10', '2025-07-15', 1, 102, '2025-05-16 11:00:05', NULL, 6000.0, 2, NULL
         );

-- Taller 3
INSERT INTO workshops (
    name, description, max_capacity, enrolled_count, start_date, end_date,
    status, created_by_employee_id, created_at, deactivated_at, price, workshop_type_id, picture_id
) VALUES (
             'Clases de Pintura al Óleo', 'Técnicas básicas y avanzadas de pintura', 10, 0,
             '2025-06-20', '2025-08-01', 1, 103, '2025-05-17 14:30:04', NULL, 7000.0, 3, NULL
         );

INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (2, 1, '2025-06-01', '2025-07-01', 'ACTIVO');

INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (3, 1, '2025-06-01', '2025-07-01', 'ACTIVO');

-- user4-taller1
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (4, 1, '2025-06-01', '2025-07-01', 'ACTIVO');

-- user5-taller2
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (5, 2, '2025-06-10', '2025-07-15', 'ACTIVO');

-- user6-taller3
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (6, 2, '2025-06-20', '2025-08-01', 'ACTIVO');


-- === VOLUNTEERS ===
INSERT INTO volunteers (id, workshop_id, description, status, created_at, deactivated_at) VALUES
                                                                                              (1, 1, 'Ayuda en logística y recepción.', 'created', NOW(), NULL),
                                                                                              (2, 2, 'Soporte en actividades recreativas.', 'created', NOW(), NULL),
                                                                                              (3, 3, 'Asistencia en administración y control.', 'created', NOW(), NULL);

-- === VOLUNTEERS_USERS ===
INSERT INTO volunteers_users (id, user_id, volunteer_id, joined_date, status, postulation) VALUES
                                                                                               (1, 2, 1, '2024-10-01', 'accepted', 'Me interesa colaborar en logística.'),
                                                                                               (2, 3, 1, '2024-10-02', 'accepted', 'Tengo experiencia previa en recepción.'),
                                                                                               (3, 4, 2, '2024-10-03', 'pending', 'Quiero participar en actividades recreativas.'),
                                                                                               (4, 5, 3, '2024-10-04', 'accepted', 'Estoy disponible para tareas administrativas.'),
                                                                                               (5, 6, 3, '2024-10-05', 'finished', 'Colaboré anteriormente en el taller. Listo para más.');

