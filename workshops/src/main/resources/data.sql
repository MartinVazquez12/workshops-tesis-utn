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
INSERT INTO volunteers ( workshop_id, description, status, created_at, deactivated_at) VALUES
                                                                                              ( 1, 'Ayuda en logística y recepción.', 'Creado', NOW(), NULL),
                                                                                              ( 2, 'Soporte en actividades recreativas.', 'Creado', NOW(), NULL),
                                                                                              ( 3, 'Asistencia en administración y control.', 'Creado', NOW(), NULL);
-- === VOLUNTEERS_USERS ===
INSERT INTO volunteers_users ( user_id, volunteer_id, joined_date, status, postulation) VALUES
                                                                                               ( 2, 1, '2024-10-01', 'Aceptado', 'Me interesa colaborar en logística.'),
                                                                                               ( 3, 1, '2024-10-02', 'Aceptado', 'Tengo experiencia previa en recepción.'),
                                                                                               ( 4, 2, '2024-10-03', 'Pendiente', 'Quiero participar en actividades recreativas.'),
                                                                                               ( 5, 3, '2024-10-04', 'Rechazado', 'Estoy disponible para tareas administrativas.'),
                                                                                               ( 6, 3, '2024-10-05', 'Rechazado', 'Colaboré anteriormente en el taller. Listo para más.');

INSERT INTO workshop_notices ( workshop_id, title, message, rol, active, image, created_at, deactivated_at, picture_id) VALUES
                                                                                                                               ( 1, 'Inicio del taller', 'El taller comenzará el lunes a las 10:00 hs.', 'Suscriptor', true, NULL, '2025-03-17 14:30:04', NULL, NULL),
                                                                                                                               ( 2, 'Reunión informativa', 'Habrá una charla de bienvenida este viernes.', 'Suscriptor', true, NULL, '2025-03-21 16:30:04', NULL, NULL),
                                                                                                                               ( 3, 'Cambio de horario', 'El horario del taller se modificó a las 14:00 hs.', 'Suscriptor', true, NULL, '2025-04-10 10:50:04', NULL, NULL),
                                                                                                                               ( 1, 'Material requerido', 'Por favor, traer cuaderno y birome para la clase.', 'Suscriptor', true, NULL, '2025-05-17 16:42:14', NULL, NULL),
                                                                                                                               ( 2, 'Asistencia', 'Confirmá tu asistencia al evento antes del jueves.', 'Suscriptor', true, NULL, '2025-05-19 19:30:06', NULL, NULL);



