--TIPOS
INSERT INTO workshop_types (type) VALUES ('General'); --1
INSERT INTO workshop_types (type) VALUES ('Multidisciplinario');--2
INSERT INTO workshop_types (type) VALUES ('Carpintería');--3
INSERT INTO workshop_types (type) VALUES ('Cerámica');--4
INSERT INTO workshop_types (type) VALUES ('Pintura');--5
INSERT INTO workshop_types (type) VALUES ('Fotografía'); --6
INSERT INTO workshop_types (type) VALUES ('Costura');--7
INSERT INTO workshop_types (type) VALUES ('Deportivo');--8
INSERT INTO workshop_types (type) VALUES ('Teatro');--9
INSERT INTO workshop_types (type) VALUES ('Cocina');--10
INSERT INTO workshop_types (type) VALUES ('Música');--11
INSERT INTO workshop_types (type) VALUES ('Dibujo');--12
INSERT INTO workshop_types (type) VALUES ('Baile');--13
INSERT INTO workshop_types (type) VALUES ('Manualidades');--14
INSERT INTO workshop_types (type) VALUES ('Jardinería');--15
INSERT INTO workshop_types (type) VALUES ('Defensa Personal');--16




--EMAILBODIES
INSERT INTO emailbodies (subject, text, type) VALUES
    ('Bienvenido al sistema', 'Tu cuenta ha sido creada exitosamente.', 'CREADO');

INSERT INTO emailbodies (subject, text, type) VALUES
    ('Cambio de contraseña', 'Si usted solicito cambio de contraseña clickee en el boton, de lo contrario ignore este correo.', 'CAMBIOCONTRA');

INSERT INTO emailbodies (subject, text, type) VALUES
    ('Cuenta eliminada', 'Tu cuenta ha sido eliminada del sistema.', 'ELIMINADO');

INSERT INTO email_count (total_emails, total_new_accounts, total_del_accounts, total_change_passwords)
VALUES (26, 21, 4, 1);




--PICTURES (Esto se debe cambiar segun desde donde lo subas, en la mac tiene que ir otro)
-- MI PC
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"88c7fd39-c802-4ea1-b804-aa246bcfb327"}'); -- Carpintería
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"9cb8d83c-005d-4ce0-8a7c-7f253172239e"}'); -- Cerámica
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"6fb50fb1-8bb2-4f00-9b42-863ea5cb4e22"}'); -- Dibujo
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"fa20c92b-e2eb-43e3-a565-e9ee37682473"}'); -- Manualidades
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"5a01f354-94df-4aee-a4f2-1bafcf3b3b09"}'); -- Fotografía
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"13a45e8a-d768-41fe-9f69-01f3a6f6d09e"}'); -- Danza
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"f915b82c-ee06-4c6e-ad8a-1df87f1012db"}'); -- Deportivo
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"852405ee-3ff7-4591-abd2-e2bee58561b2"}'); -- Teatro
/*TODO: Subir imagenes al file-manager
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"aca"}'); --Fotografia
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"aca"}'); --Yoga
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"aca}'); --Arte
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"aca"}'); --Musica
*/

--MAC TODO: Subir imagenes y pegar su uuid
/*
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"aca"}'); --Carpinteria
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"aca"}'); --Ceramica
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"aca"}'); --Dibujo
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"aca"}'); --Manualidades
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"aca"}'); --Fotografia
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"aca"}'); --Danza
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"aca"}'); --Deportivo
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"aca"}'); --Deporte
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"aca"}'); --Fotografia
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"aca"}'); --Yoga
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"aca}'); --Arte
INSERT INTO pictures (picture_url) VALUES ('{"uuid":"aca"}'); --Musica
*/





--TALLERES
-- Taller 1
INSERT INTO workshops (
    name, description, max_capacity, enrolled_count, start_date, end_date,
    status, created_by_employee_id, created_at, deactivated_at, price, workshop_type_id, picture_id
) VALUES (
             'Taller de Carpintería Básica', 'Aprendé a trabajar con madera desde cero', 20, 4,
             '2025-06-01', '2025-07-01', 1, 101, '2025-05-15 10:00:09', NULL, 5000.0, 3, 1
         );

-- Taller 2
INSERT INTO workshops (
    name, description, max_capacity, enrolled_count, start_date, end_date,
    status, created_by_employee_id, created_at, deactivated_at, price, workshop_type_id, picture_id
) VALUES (
             'Curso de Cerámica', 'Modelado y horneado de piezas de cerámica', 15, 3,
             '2025-06-10', '2025-07-15', 1, 102, '2025-05-16 11:00:05', NULL, 6000.0, 4, 2
         );

-- Taller 3
INSERT INTO workshops (
    name, description, max_capacity, enrolled_count, start_date, end_date,
    status, created_by_employee_id, created_at, deactivated_at, price, workshop_type_id, picture_id
) VALUES (
             'Taller de Dibujo Intermedio', 'Técnicas básicas y avanzadas de dibujo para los diferentes niveles', 10, 1,
             '2025-06-20', '2025-08-01', 1, 103, '2025-05-17 14:30:04', NULL, 7000.0, 3, 3
         );

-- Taller 4
INSERT INTO workshops (
    name, description, max_capacity, enrolled_count, start_date, end_date,
    status, created_by_employee_id, created_at, deactivated_at, price, workshop_type_id, picture_id
) VALUES (
             'Taller de Manualidades Básico', 'Aprendé a trabajar con diferentes manualidades desde cero', 40, 3,
             '2025-06-01', '2025-07-01', 1, 101, '2025-05-15 10:00:09', NULL, 4000.0, 14, 4
         );

-- Taller 5
INSERT INTO workshops (
    name, description, max_capacity, enrolled_count, start_date, end_date,
    status, created_by_employee_id, created_at, deactivated_at, price, workshop_type_id, picture_id
) VALUES (
             'Taller de Fotografía Intermedio', 'Un espacio para el desarrollo de la practica de toma de fotografias', 15, 3,
             '2025-06-10', '2025-07-15', 1, 102, '2025-05-16 11:00:05', NULL, 6000.0, 6, 5
         );

-- Taller 6: Danza
INSERT INTO workshops (
    name, description, max_capacity, enrolled_count, start_date, end_date,
    status, created_by_employee_id, created_at, deactivated_at, price, workshop_type_id, picture_id
) VALUES (
             'Taller de Ritmos Folcloricos',
             'Aprendé los pasos básicos y coreografías de folclore en un ambiente distendido. No necesitás experiencia previa, solo ganas de moverte y disfrutar de la música. Clases semanales con prácticas grupales y exhibiciones mensuales abiertas al público.',
             20, 8, '2025-08-10', '2025-10-15', 1, 103, '2025-07-15 14:10:01', NULL, 7200.0, 13, 6
         );

-- Taller 7: Deportivo
INSERT INTO workshops (
    name, description, max_capacity, enrolled_count, start_date, end_date,
    status, created_by_employee_id, created_at, deactivated_at, price, workshop_type_id, picture_id
) VALUES (
             'Entrenamiento Funcional para Principiantes',
             'Fortalecé tu cuerpo, mejorá tu resistencia y ganá energía con un plan de entrenamiento adaptado para todos los niveles. Las clases combinan ejercicios aeróbicos, fuerza y movilidad, en grupo reducido con seguimiento personalizado y progresivo.',
             25, 2, '2025-08-01', '2025-09-30', 1, 101, '2025-07-10 09:00:06', NULL, 6800.0, 8, 7
         );

-- Taller 8: Teatro
INSERT INTO workshops (
    name, description, max_capacity, enrolled_count, start_date, end_date,
    status, created_by_employee_id, created_at, deactivated_at, price, workshop_type_id, picture_id
) VALUES (
             'Iniciación al Teatro Juvenil',
             'Un espacio para explorar la expresión corporal, la voz y la improvisación. Ideal para quienes quieren empezar en el mundo del teatro. Se trabaja en dinámicas grupales, escenas breves y montaje de una obra final. No se requiere experiencia previa.',
             18, 2, '2025-08-05', '2025-10-05', 1, 102, '2025-07-12 12:00:10', NULL, 6500.0, 9, 8
         );


INSERT INTO workshops (
    name, description, max_capacity, enrolled_count, start_date, end_date,
    status, created_by_employee_id, created_at, deactivated_at, price, workshop_type_id, picture_id
) VALUES (
             'Fotografía: Capturá Momentos Increíbles',
             'Aprendé a tomar fotos impactantes usando cámara. Se abordan conceptos básicos de composición, luz, encuadre y edición con apps gratuitas. Ideal para quienes quieren mejorar sus fotos en redes sociales para su negocio.',
             15, 0, '2025-08-12', '2025-09-30', 1, 104, '2025-07-20 10:30:10', NULL, 5500.0, 6, NULL
         );

-- Taller 10: Yoga (1)
INSERT INTO workshops (
    name, description, max_capacity, enrolled_count, start_date, end_date,
    status, created_by_employee_id, created_at, deactivated_at, price, workshop_type_id, picture_id
) VALUES (
             'Yoga Suave para el Bienestar Diario',
             'Clases diseñadas para reducir el estrés, mejorar la flexibilidad y fomentar el equilibrio cuerpo-mente. No se requiere experiencia previa. Ideal para personas que buscan reconectarse con su cuerpo a través de la respiración consciente y el movimiento suave.',
             20, 0, '2025-08-15', '2025-10-10', 1, 105, '2025-07-21 09:15:10', NULL, 6000.0, 1, NULL
         );

-- Taller 11: Arte Para Niños (12)
INSERT INTO workshops (
    name, description, max_capacity, enrolled_count, start_date, end_date,
    status, created_by_employee_id, created_at, deactivated_at, price, workshop_type_id, picture_id
) VALUES (
             'Explorando el Arte: Pintura y Creatividad Infantil',
             'Un espacio pensado para que niñas y niños desarrollen su creatividad a través de actividades de dibujo, pintura y collage. Se estimula la expresión personal con técnicas simples, materiales seguros y juegos artísticos en grupo.',
             25, 0, '2025-08-10', '2025-09-25', 1, 106, '2025-07-22 14:00:05', NULL, 4800.0, 12, NULL
         );

-- Taller 12: Música (11)
INSERT INTO workshops (
    name, description, max_capacity, enrolled_count, start_date, end_date,
    status, created_by_employee_id, created_at, deactivated_at, price, workshop_type_id, picture_id
) VALUES (
             'Introducción a la Música con Instrumentos Básicos',
             'Aprendé ritmos, melodías y coordinación con instrumentos como teclado, guitarra y percusión menor. No se requiere saber música. Ideal para quienes desean comenzar desde cero en un entorno grupal y amigable.',
             18, 0, '2025-08-18', '2025-10-12', 1, 107, '2025-07-23 11:10:05', NULL, 6200.0, 11, NULL
         );



-- TALLER 1 - Lunes, Miércoles, Viernes
INSERT INTO workshop_availabilities (workshop_id, day_of_week, start_time, end_time) VALUES
                                                                                         (1, '1', '14:00:00', '17:00:00'),
                                                                                         (1, '3', '14:00:00', '17:00:00'),
                                                                                         (1, '5', '14:00:00', '17:00:00');

-- TALLER 2 - Martes, Jueves, Sábado
INSERT INTO workshop_availabilities (workshop_id, day_of_week, start_time, end_time) VALUES
                                                                                         (2, '2', '15:00:00', '18:00:00'),
                                                                                         (2, '4', '15:00:00', '18:00:00'),
                                                                                         (2, '6', '15:00:00', '18:00:00');

-- TALLER 3 - Lunes, Miércoles, Viernes
INSERT INTO workshop_availabilities (workshop_id, day_of_week, start_time, end_time) VALUES
                                                                                         (3, '1', '16:00:00', '19:00:00'),
                                                                                         (3, '3', '16:00:00', '19:00:00'),
                                                                                         (3, '5', '16:00:00', '19:00:00');

-- TALLER 4 - Martes, Jueves, Domingo
INSERT INTO workshop_availabilities (workshop_id, day_of_week, start_time, end_time) VALUES
                                                                                         (4, '2', '14:30:00', '17:30:00'),
                                                                                         (4, '4', '14:30:00', '17:30:00'),
                                                                                         (4, '0', '14:30:00', '17:30:00');

-- TALLER 5 - Lunes, Martes, Miércoles, Jueves
INSERT INTO workshop_availabilities (workshop_id, day_of_week, start_time, end_time) VALUES
                                                                                         (5, 'Lunes', '15:30:00', '18:30:00'),
                                                                                         (5, 'Martes', '15:30:00', '18:30:00'),
                                                                                         (5, 'Miércoles', '15:30:00', '18:30:00'),
                                                                                         (5, 'Jueves', '15:30:00', '18:30:00');

-- TALLER 6 - Miércoles, Viernes, Sábado
INSERT INTO workshop_availabilities (workshop_id, day_of_week, start_time, end_time) VALUES
                                                                                         (6, 'Miércoles', '14:00:00', '16:30:00'),
                                                                                         (6, 'Viernes', '14:00:00', '16:30:00'),
                                                                                         (6, 'Sábado', '14:00:00', '16:30:00');

-- TALLER 7 - Lunes, Miércoles, Viernes, Domingo
INSERT INTO workshop_availabilities (workshop_id, day_of_week, start_time, end_time) VALUES
                                                                                         (7, 'Lunes', '16:30:00', '19:30:00'),
                                                                                         (7, 'Miércoles', '16:30:00', '19:30:00'),
                                                                                         (7, 'Viernes', '16:30:00', '19:30:00'),
                                                                                         (7, 'Domingo', '16:30:00', '19:30:00');

-- TALLER 8 - Martes, Jueves, Sábado
INSERT INTO workshop_availabilities (workshop_id, day_of_week, start_time, end_time) VALUES
                                                                                         (8, 'Martes', '15:00:00', '17:00:00'),
                                                                                         (8, 'Jueves', '15:00:00', '17:00:00'),
                                                                                         (8, 'Sábado', '15:00:00', '17:00:00');

--Taller 9: Fotografia (6)
INSERT INTO workshop_availabilities (workshop_id, day_of_week, start_time, end_time) VALUES
                                                                                         (9, 'Lunes', '18:00:00', '20:00:00'),
                                                                                         (9, 'Miércoles', '18:00:00', '20:00:00');

--Taller 10: Yoga (1)
INSERT INTO workshop_availabilities (workshop_id, day_of_week, start_time, end_time) VALUES
                                                                                         (10, 'Martes', '18:00:00', '20:00:00'),
                                                                                         (10, 'Jueves', '18:00:00', '20:00:00');

--Taller 11: Arte Para Niños (12)
INSERT INTO workshop_availabilities (workshop_id, day_of_week, start_time, end_time) VALUES
                                                                                         (11, 'Lunes', '18:00:00', '20:00:00'),
                                                                                         (11, 'Miércoles', '18:00:00', '20:00:00');

--Taller 12: Musica (11)
INSERT INTO workshop_availabilities (workshop_id, day_of_week, start_time, end_time) VALUES
                                                                                         (12, 'Jueves', '19:00:00', '20:00:00'),
                                                                                         (12, 'Sábado', '19:00:00', '20:00:00');


--WORKSHOP X USER
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (1, 1, '2025-06-01', '2025-07-01', 'ACTIVO');

INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (1, 2, '2025-06-01', '2025-07-01', 'ACTIVO');

INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (1,9, '2025-06-01', '2025-07-01', 'ACTIVO');

INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (1, 7, '2025-06-01', '2025-07-01', 'ACTIVO');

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

-- Suscripciones para talleres 1, 2, 3 (1 suscriptor cada uno)
-- user7-taller1
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (7, 1, '2025-05-15', '2025-07-15', 'ACTIVO');

-- user8-taller2
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (8, 2, '2025-05-20', '2025-07-20', 'ACTIVO');

-- user9-taller3
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (9, 3, '2025-05-25', '2025-07-25', 'ACTIVO');

-- Taller 4 (3 suscriptores: users 10, 11, 12)
-- user10-taller4
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (10, 4, '2025-06-01', '2025-08-01', 'ACTIVO');

-- user11-taller4
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (11, 4, '2025-06-03', '2025-08-03', 'ACTIVO');

-- user12-taller4
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (12, 4, '2025-06-05', '2025-08-05', 'ACTIVO');

-- Taller 5 (3 suscriptores: users 13, 14, 15)
-- user13-taller5
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (13, 5, '2025-06-08', '2025-08-08', 'ACTIVO');

-- user14-taller5
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (14, 5, '2025-06-10', '2025-08-10', 'ACTIVO');

-- user15-taller5
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (15, 5, '2025-06-12', '2025-08-12', 'ACTIVO');

-- Taller 6 (8 suscriptores: users 7, 8, 9, 10, 11, 12, 13, 16)
-- user7-taller6 (segunda suscripción)
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (7, 6, '2025-06-15', '2025-08-15', 'ACTIVO');

-- user8-taller6 (segunda suscripción)
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (8, 6, '2025-06-16', '2025-08-16', 'ACTIVO');

-- user9-taller6 (segunda suscripción)
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (9, 6, '2025-06-17', '2025-08-17', 'ACTIVO');

-- user10-taller6 (segunda suscripción)
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (10, 6, '2025-06-18', '2025-08-18', 'ACTIVO');

-- user11-taller6 (segunda suscripción)
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (11, 6, '2025-06-19', '2025-08-19', 'ACTIVO');

-- user12-taller6 (segunda suscripción)
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (12, 6, '2025-06-20', '2025-08-20', 'ACTIVO');

-- user13-taller6 (segunda suscripción)
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (13, 6, '2025-06-21', '2025-08-21', 'ACTIVO');

-- user16-taller6
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (16, 6, '2025-06-22', '2025-08-22', 'ACTIVO');

-- Taller 7 (2 suscriptores: users 14, 15)
-- user14-taller7 (segunda suscripción)
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (14, 7, '2025-06-25', '2025-08-25', 'ACTIVO');

-- user15-taller7 (segunda suscripción)
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (15, 7, '2025-06-26', '2025-08-26', 'ACTIVO');

-- Taller 8 (2 suscriptores: users 7, 16)
-- user7-taller8 (tercera suscripción)
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (7, 8, '2025-06-28', '2025-08-28', 'ACTIVO');

-- user16-taller8 (segunda suscripción)
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (16, 8, '2025-06-29', '2025-08-29', 'ACTIVO');







-- === VOLUNTEERS ===
INSERT INTO volunteers (workshop_id, description, status, created_at, deactivated_at) VALUES
-- Taller 1: Carpintería Básica
(1, 'Colaboración en la preparación de materiales, orden del espacio de trabajo y asistencia en el registro de participantes.', 'Creado', NOW(), NULL),

-- Taller 2: Cerámica
(2, 'Apoyo en la organización de materiales, limpieza de herramientas y acompañamiento en tareas simples durante las clases.', 'Creado', NOW(), NULL),

-- Taller 3: Dibujo Intermedio
(3, 'Asistencia en el armado del aula, control de inscripciones y entrega de materiales de trabajo a los alumnos.', 'Creado', NOW(), NULL),

-- Taller 4: Manualidades Básico
(4, 'Ayuda con la disposición de materiales, orientación básica a participantes nuevos y soporte durante las actividades prácticas.', 'Creado', NOW(), NULL),

-- Taller 6: Ritmos Folclóricos
(6, 'Apoyo logístico durante las clases, asistencia a participantes con movilidad reducida y colaboración en prácticas grupales.', 'Creado', NOW(), NULL),

-- Taller 8: Teatro Juvenil
(8, 'Soporte en organización del espacio escénico, entrega de vestuario y asistencia a jóvenes durante los ensayos.', 'Creado', NOW(), NULL);








-- === VOLUNTEERS_USERS ===
INSERT INTO volunteers_users ( user_id, volunteer_id, joined_date, status, postulation) VALUES
                                                                                               ( 2, 1, '2025-07-01', 'Aceptado', 'Me interesa colaborar en logística.'),
                                                                                               ( 3, 1, '2025-09-02', 'Aceptado', 'Tengo experiencia previa en recepción.'),
                                                                                               ( 4, 2, '2025-10-03', 'Aceptado', 'Quiero participar en actividades recreativas.'),
                                                                                               ( 5, 2, '2025-10-04', 'Rechazado', 'Estoy disponible para tareas administrativas.'),
                                                                                               ( 6, 2, '2025-10-05', 'Rechazado', 'Colaboré anteriormente en el taller. Listo para más.'),
                                                                                               ( 7, 2, '2025-10-03', 'Pendiente', 'Quiero participar en actividades recreativas.'),
                                                                                               ( 8, 3, '2025-10-04', 'Rechazado', 'Estoy disponible para tareas administrativas.'),
                                                                                               ( 10, 3, '2025-10-05', 'Rechazado', 'Colaboré anteriormente en el taller. Listo para más.'),
                                                                                               (11, 3, '2025-10-03', 'Pendiente', 'Me gustaría colaborar en este taller porque tengo experiencia con niños y disfruto ayudando en actividades educativas y creativas. Creo que puedo aportar organización y buena energía al grupo.'),
                                                                                               (18, 4, '2025-06-03', 'Pendiente', 'Estoy interesado en participar como voluntario para acompañar y brindar apoyo durante las clases. Me entusiasma formar parte de actividades culturales y contribuir con buena disposición.'),
                                                                                               (1, 3, '2025-05-03', 'Aceptado', 'Me gustaría ofrecer mi ayuda en el taller de carpintería. Tengo tiempo disponible y me interesa aprender mientras colaboro en la organización del espacio y el manejo de materiales.'),
                                                                                               (1, 4, '2025-02-03', 'Aceptado', 'Quiero sumarme como voluntario para colaborar con tareas sencillas en el taller. Me interesa estar en contacto con personas y apoyar desde la logística y el orden general.'),
                                                                                               (1, 6, '2025-03-03', 'Aceptado', 'Tengo interés en participar en actividades prácticas. Me gustaría ayudar en la preparación del aula y colaborar con quienes asisten, desde un rol tranquilo pero comprometido.'),
                                                                                               ( 8, 3, '2025-10-04', 'Rechazado', 'Estoy disponible para tareas administrativas.');











--AVISOS TODO: Agregar 10 más
INSERT INTO workshop_notices ( workshop_id, title, message, rol, active, image, created_at, deactivated_at, picture_id) VALUES
                                                                                                                               ( 1, 'Inicio del taller', 'El taller comenzará el lunes a las 10:00 hs.', 'Suscriptor', true, NULL, '2025-03-17 14:30:04', NULL, NULL),
                                                                                                                               ( 2, 'Reunión informativa', 'Habrá una charla de bienvenida este viernes.', 'Suscriptor', true, NULL, '2025-03-21 16:30:04', NULL, NULL),
                                                                                                                               ( 3, 'Cambio de horario', 'El horario del taller se modificó a las 14:00 hs.', 'Suscriptor', true, NULL, '2025-04-10 10:50:04', NULL, NULL),
                                                                                                                               ( 1, 'Material requerido', 'Por favor, traer cuaderno y birome para la clase.', 'Suscriptor', true, NULL, '2025-05-17 16:42:14', NULL, NULL),
                                                                                                                               ( 2, 'Asistencia', 'Confirmá tu asistencia al evento antes del jueves.', 'Suscriptor', true, NULL, '2025-05-19 19:30:06', NULL, NULL);



