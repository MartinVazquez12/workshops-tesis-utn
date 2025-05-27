INSERT INTO workshop_types (type) VALUES ('Carpintería');
INSERT INTO workshop_types (type) VALUES ('Cerámica');
INSERT INTO workshop_types (type) VALUES ('Pintura');
INSERT INTO workshop_types (type) VALUES ('Fotografía');
INSERT INTO workshop_types (type) VALUES ('Costura');
INSERT INTO workshop_types (type) VALUES ('Deportivo');

INSERT INTO emailbodies (subject, text, type) VALUES
    ('¡Bienvenido al sistema', 'Tu cuenta ha sido creada exitosamente.', 'CREADO');

INSERT INTO emailbodies (subject, text, type) VALUES
    ('Cambio de contraseña', 'Link de cambio de contraseña.', 'CAMBIOCONTRA');

INSERT INTO emailbodies (subject, text, type) VALUES
    ('Cuenta eliminada', 'Tu cuenta ha sido eliminada del sistema.', 'ELIMINADO');
