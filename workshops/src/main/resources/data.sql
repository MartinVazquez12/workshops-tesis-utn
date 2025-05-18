INSERT INTO workshop_types (type) VALUES ('Carpintería');
INSERT INTO workshop_types (type) VALUES ('Cerámica');
INSERT INTO workshop_types (type) VALUES ('Pintura');
INSERT INTO workshop_types (type) VALUES ('Fotografía');
INSERT INTO workshop_types (type) VALUES ('Costura');
INSERT INTO workshop_types (type) VALUES ('Deportivo');

-- WORKSHOP 1: Carpintería
INSERT INTO workshops (name, description, max_capacity, enrolled_count, start_date, end_date, status, created_by_employee_id, logo, created_at, deactivated_at, price, workshop_type_id)
VALUES ('Taller de Carpintería Básica', 'Aprendé a usar herramientas de carpintería desde cero.', 20, 1, '2025-06-01', '2025-07-01', true, 1, 'carpinteria.png', CURRENT_TIMESTAMP, NULL, 0.0, 1);

-- WORKSHOP 2: Pintura
INSERT INTO workshops (name, description, max_capacity, enrolled_count, start_date, end_date, status, created_by_employee_id, logo, created_at, deactivated_at, price, workshop_type_id)
VALUES ('Taller de Pintura Creativa', 'Explorá tu creatividad con técnicas modernas de pintura.', 15, 1, '2025-06-05', '2025-07-05', true, 1, 'pintura.png', CURRENT_TIMESTAMP, NULL, 0.0, 3);

-- AVAILABILITIES (ejemplo: lunes y martes)
INSERT INTO workshop_availabilities (workshop_id, day_of_week, start_time, end_time)
VALUES (1, '1', '10:00:00', '12:00:00');

INSERT INTO workshop_availabilities (workshop_id, day_of_week, start_time, end_time)
VALUES (2, '2', '14:00:00', '16:00:00');

-- Usuario 1 inscripto a ambos workshops
INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (1, 1, '2025-05-15', '2025-07-01', 'ACTIVO');

INSERT INTO workshop_users (user_id, workshop_id, enrollment_date, expiration_date, status)
VALUES (1, 2, '2025-05-15', '2025-07-05', 'ACTIVO');
