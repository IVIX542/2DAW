CREATE TABLE ciudades (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    provincia VARCHAR(100) NOT NULL,
    comunidad_autonoma VARCHAR(100) NOT NULL
);

CREATE TABLE habitantes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    fecha_nacimiento DATE NOT NULL,
    ciudad_id INT,
    FOREIGN KEY (ciudad_id) REFERENCES ciudades(id)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);

CREATE TABLE empadronamientos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    direccion VARCHAR(150) NOT NULL,
    fecha_alta DATE NOT NULL,
    habitante_id INT NOT NULL UNIQUE,
    FOREIGN KEY (habitante_id) REFERENCES habitantes(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

CREATE TABLE profesiones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(250) NOT NULL
);

CREATE TABLE habitantes_profesiones (
    habitante_id INT NOT NULL,
    profesion_id INT NOT NULL,
    PRIMARY KEY (habitante_id, profesion_id),
    FOREIGN KEY (habitante_id) REFERENCES habitantes(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    FOREIGN KEY (profesion_id) REFERENCES profesiones(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

INSERT INTO ciudades
    (nombre, provincia, comunidad_autonoma)
VALUES
    ('Valdemoro', 'Madrid', 'Comunidad de Madrid'),
    ('Pinto', 'Madrid', 'Comunidad de Madrid'),
    ('Toledo', 'Toledo', 'Castilla-La Mancha'),
    ('Segovia', 'Segovia', 'Castilla y León');

INSERT INTO habitantes
    (nombre, apellidos, fecha_nacimiento, ciudad_id)
VALUES
    ('Laura', 'García López', '1995-03-15', 1),
    ('Carlos', 'Martín Ruiz', '1988-07-22', 1),
    ('Ana', 'Sánchez Pérez', '2000-01-10', 2),
    ('David', 'Fernández Gómez', '1992-11-05', 2),
    ('Lucía', 'Rodríguez Díaz', '1998-06-18', 3),
    ('Pablo', 'Moreno García', '1985-09-25', 3),
    ('Elena', 'Jiménez Torres', '1999-04-12', NULL),
    ('Daniel', 'Romero Alonso', '1993-12-03', NULL);

INSERT INTO empadronamientos
    (direccion, fecha_alta, habitante_id)
VALUES
    ('Calle Mayor 10', '2020-03-15', 1),
    ('Calle del Parque 8', '2019-06-20', 2),
    ('Avenida de España 12', '2022-01-10', 3),
    ('Calle Real 25', '2021-09-05', 4),
    ('Calle del Sol 16', '2023-04-18', 5);

INSERT INTO profesiones (nombre, descripcion)
VALUES
    ('Profesor', 'Profesional de la enseñanza'),
    ('Programador', 'Desarrollo de aplicaciones informáticas'),
    ('Electricista', 'Instalaciones eléctricas'),
    ('Fotógrafo', 'Realización de fotografías'),
    ('Administrativo', 'Gestión de tareas administrativas');

INSERT INTO habitantes_profesiones
    (habitante_id, profesion_id)
VALUES
    (1, 1), (1, 2),
    (2, 3),
    (3, 2), (3, 4),
    (4, 5),
    (5, 1),
    (6, 3);
