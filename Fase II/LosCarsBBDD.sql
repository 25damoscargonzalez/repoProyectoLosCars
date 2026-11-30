DROP DATABASE IF EXISTS LosCars;
CREATE DATABASE LosCars;
USE LosCars;

CREATE TABLE usuario(
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100) NOT NULL,
email VARCHAR(100) NOT NULL UNIQUE,
contrasena VARCHAR(255) NOT NULL,
puntos INT NOT NULL DEFAULT 0,
fecha_registro DATE NOT NULL
);

CREATE TABLE marca(
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100) NOT NULL,
pais_origen VARCHAR(100)
);

CREATE TABLE modelo(
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100) NOT NULL,
anio_inicio_fab YEAR,
anio_final_fab YEAR,
carroceria ENUM('Urbano', 'Compacto', 'Sedan', 'Berlina', 'Familiar', 'Cupe', 'Descapotable', 'Deportivo', 'Todoterreno', 'Furgoneta', 'Pickup'),
id_marca INT NOT NULL,
FOREIGN KEY (id_marca) REFERENCES marca(id)
);

CREATE TABLE taller(
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100) NOT NULL,
direccion VARCHAR(200)
);

CREATE TABLE venta(
id INT AUTO_INCREMENT PRIMARY KEY,
tipo ENUM('vehiculo', 'pieza') NOT NULL,
estado ENUM('disponible', 'reservada', 'vendida') NOT NULL DEFAULT 'disponible',
precio DECIMAL(10,2) NOT NULL,
id_usuario INT NOT NULL,
FOREIGN KEY (id_usuario) REFERENCES usuario(id)
);

CREATE TABLE vehiculo(
id INT AUTO_INCREMENT PRIMARY KEY,
anio YEAR,
id_modelo INT NOT NULL,
id_venta INT NULL,
FOREIGN KEY (id_modelo) REFERENCES modelo(id),
FOREIGN KEY (id_venta) REFERENCES venta(id)
);

CREATE TABLE pieza(
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100) NOT NULL,
referencias VARCHAR(200),
id_venta INT NULL,
FOREIGN KEY (id_venta) REFERENCES venta(id)
);

CREATE TABLE componente(
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100) NOT NULL,
tipo ENUM('color', 'cristales', 'tapiceria', 'ruedas'),
id_vehiculo INT NOT NULL,
FOREIGN KEY (id_vehiculo) REFERENCES vehiculo(id)
);

CREATE TABLE diseno(
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100) NOT NULL,
licencia VARCHAR(100),
autor VARCHAR(100),
tipo ENUM('personal', 'terceros') NOT NULL,
fecha_creacion DATE NOT NULL,
id_usuario INT NOT NULL,
id_vehiculo INT NOT NULL,
FOREIGN KEY (id_usuario) REFERENCES usuario(id),
FOREIGN KEY (id_vehiculo) REFERENCES vehiculo(id)
);

CREATE TABLE publicacion(
id INT AUTO_INCREMENT PRIMARY KEY,
descripcion VARCHAR(500),
fecha_publicacion DATETIME NOT NULL,
id_usuario INT NOT NULL,
FOREIGN KEY (id_usuario) REFERENCES usuario(id)
);

CREATE TABLE comentario(
id INT AUTO_INCREMENT PRIMARY KEY,
texto VARCHAR(500) NOT NULL,
fecha_envio DATETIME NOT NULL,
id_usuario INT NOT NULL,
id_publicacion INT NOT NULL,
FOREIGN KEY (id_usuario) REFERENCES usuario(id),
FOREIGN KEY (id_publicacion) REFERENCES publicacion(id)
);

CREATE TABLE conversacion(
id INT AUTO_INCREMENT PRIMARY KEY,
tipo ENUM('grupo', 'privado') NOT NULL,
fecha_creacion DATETIME NOT NULL
);


CREATE TABLE grupo(
id INT PRIMARY KEY,
nombre VARCHAR(100) NOT NULL,
descripcion VARCHAR(500),
FOREIGN KEY (id) REFERENCES conversacion(id)
);

CREATE TABLE mensaje(
id INT AUTO_INCREMENT PRIMARY KEY,
texto VARCHAR(1000) NOT NULL,
fecha_envio DATETIME NOT NULL,
id_conversacion INT NOT NULL,
id_usuario INT NOT NULL,
FOREIGN KEY (id_conversacion) REFERENCES conversacion(id),
FOREIGN KEY (id_usuario) REFERENCES usuario(id)
);

CREATE TABLE valoracion(
id INT AUTO_INCREMENT PRIMARY KEY,
puntuacion TINYINT NOT NULL CHECK (puntuacion BETWEEN 1 AND 5),
comentario VARCHAR(500),
id_venta INT NULL,
id_taller INT NULL,
FOREIGN KEY (id_venta) REFERENCES venta(id),
FOREIGN KEY (id_taller) REFERENCES taller(id)
);

CREATE TABLE minijuego(
id INT AUTO_INCREMENT PRIMARY KEY,
nombre VARCHAR(100) NOT NULL,
puntos_maximos INT NOT NULL
);

CREATE TABLE partida(
id INT AUTO_INCREMENT PRIMARY KEY,
puntos_ganados INT NOT NULL,
fecha_partida DATETIME NOT NULL,
id_usuario INT NOT NULL,
id_minijuego INT NOT NULL,
FOREIGN KEY (id_usuario) REFERENCES usuario(id),
FOREIGN KEY (id_minijuego) REFERENCES minijuego(id)
);

CREATE TABLE sorteo(
id INT AUTO_INCREMENT PRIMARY KEY,
fecha_sorteo DATE NOT NULL,
datos_recompensa VARCHAR(500)
);

CREATE TABLE participacion(
id INT AUTO_INCREMENT PRIMARY KEY,
fecha_participacion DATETIME NOT NULL,
id_usuario INT NOT NULL,
id_sorteo INT NOT NULL,
FOREIGN KEY (id_usuario) REFERENCES usuario(id),
FOREIGN KEY (id_sorteo) REFERENCES sorteo(id)
);

CREATE TABLE recompensa(
id INT AUTO_INCREMENT PRIMARY KEY,
nombre_recompensa VARCHAR(100) NOT NULL,
coste_puntos INT NOT NULL,
descripcion VARCHAR(500)
);

CREATE TABLE canje(
id INT AUTO_INCREMENT PRIMARY KEY,
fecha_canje DATETIME NOT NULL,
puntos_gastados INT NOT NULL,
id_usuario INT NOT NULL,
FOREIGN KEY (id_usuario) REFERENCES usuario(id)
);

CREATE TABLE competicion(
id INT AUTO_INCREMENT PRIMARY KEY,
nombre_competicion VARCHAR(100) NOT NULL,
disciplina VARCHAR(100)
);

CREATE TABLE resultado(
id INT AUTO_INCREMENT PRIMARY KEY,
posicion INT NOT NULL,
id_competicion INT NOT NULL,
id_usuario INT NOT NULL,
FOREIGN KEY (id_competicion) REFERENCES competicion(id),
FOREIGN KEY (id_usuario) REFERENCES usuario(id)
);

CREATE TABLE noticia(
id INT AUTO_INCREMENT PRIMARY KEY,
titulo VARCHAR(150) NOT NULL,
resumen VARCHAR(500),
id_competicion INT NOT NULL,
FOREIGN KEY (id_competicion) REFERENCES competicion(id)
);

CREATE TABLE usuario_vehiculo(
id_usuario INT NOT NULL,
id_vehiculo INT NOT NULL,
PRIMARY KEY (id_usuario, id_vehiculo),
FOREIGN KEY (id_usuario) REFERENCES usuario(id),
FOREIGN KEY (id_vehiculo) REFERENCES vehiculo(id)
);

CREATE TABLE me_gusta(
id_usuario INT NOT NULL,
id_publicacion INT NOT NULL,
PRIMARY KEY (id_usuario, id_publicacion),
FOREIGN KEY (id_usuario) REFERENCES usuario(id),
FOREIGN KEY (id_publicacion) REFERENCES publicacion(id)
);

CREATE TABLE favorito(
id_usuario INT NOT NULL,
id_publicacion INT NOT NULL,
PRIMARY KEY (id_usuario, id_publicacion),
FOREIGN KEY (id_usuario) REFERENCES usuario(id),
FOREIGN KEY (id_publicacion) REFERENCES publicacion(id)
);

CREATE TABLE seguidor(
id_seguidor INT NOT NULL,
id_seguido INT NOT NULL,
PRIMARY KEY (id_seguidor, id_seguido),
FOREIGN KEY (id_seguidor) REFERENCES usuario(id),
FOREIGN KEY (id_seguido) REFERENCES usuario(id),
CHECK (id_seguidor <> id_seguido)
);


CREATE TABLE bloqueo(
id_bloqueador INT NOT NULL,
id_bloqueado INT NOT NULL,
PRIMARY KEY (id_bloqueador, id_bloqueado),
FOREIGN KEY (id_bloqueador) REFERENCES usuario(id),
FOREIGN KEY (id_bloqueado) REFERENCES usuario(id),
CHECK (id_bloqueador <> id_bloqueado)
);

CREATE TABLE usuario_conversacion(
id_usuario INT NOT NULL,
id_conversacion INT NOT NULL,
PRIMARY KEY (id_usuario, id_conversacion),
FOREIGN KEY (id_usuario) REFERENCES usuario(id),
FOREIGN KEY (id_conversacion) REFERENCES conversacion(id)
);


CREATE TABLE canje_recompensa(
id_canje INT NOT NULL,
id_recompensa INT NOT NULL,
PRIMARY KEY (id_canje, id_recompensa),
FOREIGN KEY (id_canje) REFERENCES canje(id),
FOREIGN KEY (id_recompensa) REFERENCES recompensa(id)
);


CREATE TABLE usuario_competicion(
id_usuario INT NOT NULL,
id_competicion INT NOT NULL,
PRIMARY KEY (id_usuario, id_competicion),
FOREIGN KEY (id_usuario) REFERENCES usuario(id),
FOREIGN KEY (id_competicion) REFERENCES competicion(id)
);



INSERT INTO usuario(nombre, email, contrasena, puntos, fecha_registro)
VALUES
('Marcos', 'marcostallone@gmail.com', '123', 160, CURDATE()),
('Lucia', 'lucia@gmail.com', '123', 80, CURDATE()),
('Alejandro Perez', 'alejandro@gmail.com', '123', 0, CURDATE());

INSERT INTO marca(nombre, pais_origen)
VALUES
('Ebro', 'España'),
('Opel', 'Alemania');

INSERT INTO modelo(nombre, anio_inicio_fab, anio_final_fab, carroceria, id_marca)
VALUES
('Corsa', 2025, 2026, 'Urbano', 2),
('s400', 2024, 2026, 'Todoterreno', 1);

INSERT INTO taller(nombre, direccion)
VALUES ('Taller Lopez', 'Calle Mayor 12, Sevilla');

INSERT INTO venta(tipo, estado, precio, id_usuario)
VALUES
('vehiculo', 'disponible', 9500.00, 1),
('pieza', 'disponible', 120.00, 2);

INSERT INTO vehiculo(anio, id_modelo, id_venta)
VALUES
(2026, 1, 1),
(2026, 2, NULL);

INSERT INTO pieza(nombre, referencias, id_venta)
VALUES ('Retrovisor izquierdo', 'REF-4521', 2);

INSERT INTO componente(nombre, tipo, id_vehiculo)
VALUES
('Azul', 'color', 2),
('Llantas deportivas', 'ruedas', 2);

INSERT INTO diseno(nombre, licencia, autor, tipo, fecha_creacion, id_usuario, id_vehiculo)
VALUES ('GTR', 'Propietario', 'Alejandro Perez', 'terceros', '2026-11-01', 3, 2);

INSERT INTO publicacion(descripcion, fecha_publicacion, id_usuario)
VALUES ('Mi nuevo coche', '2026-02-20 18:30:00', 1);

INSERT INTO comentario(texto, fecha_envio, id_usuario, id_publicacion)
VALUES ('Que guay!!', '2026-02-21 10:15:00', 2, 1);

INSERT INTO conversacion(tipo, fecha_creacion)
VALUES
('privado', NOW()),
('grupo', NOW());

INSERT INTO grupo(id, nombre, descripcion)
VALUES (2, 'LosCars', 'Prueba');

INSERT INTO mensaje(texto, fecha_envio, id_conversacion, id_usuario)
VALUES ('Hola, que tal??', NOW(), 1, 1);

INSERT INTO valoracion(puntuacion, comentario, id_venta, id_taller)
VALUES
(5, 'Muy buen vendedor', 1, NULL),
(4, 'Buen servicio', NULL, 1);

INSERT INTO minijuego(nombre, puntos_maximos)
VALUES ('Carrera de reflejos', 1000);

INSERT INTO partida(puntos_ganados, fecha_partida, id_usuario, id_minijuego)
VALUES (850, NOW(), 1, 1);

INSERT INTO sorteo(fecha_sorteo, datos_recompensa)
VALUES ('2026-12-24', 'Kit de limpieza para coche');

INSERT INTO participacion(fecha_participacion, id_usuario, id_sorteo)
VALUES (NOW(), 2, 1);

INSERT INTO recompensa(nombre_recompensa, coste_puntos, descripcion)
VALUES ('Pegatina LosCars', 50, 'Pegatina oficial de la app');

INSERT INTO canje(fecha_canje, puntos_gastados, id_usuario)
VALUES (NOW(), 50, 1);

INSERT INTO canje_recompensa(id_canje, id_recompensa)
VALUES (1, 1);

INSERT INTO competicion(nombre_competicion, disciplina)
VALUES ('Copa LosCars', 'Drift');

INSERT INTO resultado(posicion, id_competicion, id_usuario)
VALUES (1, 1, 1);

INSERT INTO noticia(titulo, resumen, id_competicion)
VALUES ('Arranca la Copa LosCars', 'Comienza la primera competicion de drift de la comunidad.', 1);

INSERT INTO usuario_vehiculo(id_usuario, id_vehiculo)
VALUES (1, 2);

INSERT INTO me_gusta(id_usuario, id_publicacion)
VALUES (2, 1);

INSERT INTO favorito(id_usuario, id_publicacion)
VALUES (2, 1);

INSERT INTO seguidor(id_seguidor, id_seguido)
VALUES (2, 1);

INSERT INTO bloqueo(id_bloqueador, id_bloqueado)
VALUES (3, 2);

INSERT INTO usuario_conversacion(id_usuario, id_conversacion)
VALUES (1, 1), (2, 1), (1, 2), (2, 2), (3, 2);

INSERT INTO usuario_competicion(id_usuario, id_competicion)
VALUES (1, 1);