-- Base de datos del Proyecto Formativo Smart Meal
-- Evidencia GA7-220501096-AA2-EV02 (Servlets + JSP + JDBC)

CREATE DATABASE IF NOT EXISTS smart_meal
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE smart_meal;

CREATE TABLE IF NOT EXISTS USUARIO (
    id_usuario INT AUTO_INCREMENT NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL,
    contrasena VARCHAR(255) NOT NULL,
    fecha_nacimiento DATE NOT NULL,
    peso_kg DECIMAL(5,2) NOT NULL,
    altura_cm INT NOT NULL,
    objetivo VARCHAR(50) NOT NULL,
    fecha_registro TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_usuario PRIMARY KEY (id_usuario),
    CONSTRAINT uq_usuario_email UNIQUE (email),
    CONSTRAINT chk_usuario_peso CHECK (peso_kg > 0),
    CONSTRAINT chk_usuario_altura CHECK (altura_cm > 0)
) ENGINE=InnoDB;

INSERT IGNORE INTO USUARIO (nombre, email, contrasena, fecha_nacimiento, peso_kg, altura_cm, objetivo) VALUES
('Pedro Pablo Rivas', 'pedro.rivas@smartmeal.co', '$2b$12$HashSeguro2026', '2003-05-14', 95.00, 184, 'Pérdida de peso'),
('Laura Camila Gomez', 'laura.gomez@smartmeal.co', '$2b$12$HashSeguro2026', '2001-08-22', 64.50, 168, 'Mantenimiento');
