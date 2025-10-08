/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  Felipe Rodriguez
 * Created: 1 sept 2025
 */
DROP DATABASE IF EXISTS stockdb;

-- Crear base de datos
CREATE DATABASE stockdb;
USE stockdb;

-- Crear tabla Roles
CREATE TABLE Roles (
    id INT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(20) NOT NULL,
    PRIMARY KEY(id)
);

-- Crear tabla Persona
CREATE TABLE Persona (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_p VARCHAR(100) NOT NULL,
    cantidad INT NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    pais VARCHAR(50),
    rol_id INT NOT NULL,
    profesion VARCHAR(100),
    FOREIGN KEY (rol_id) REFERENCES Roles(id)
);

-- Insertar algunos datos en Roles
INSERT INTO Roles (Name) VALUES 
('Computador'),
('PS5'),
('XBOX X');

-- Insertar datos en Persona (usando IDs de Roles)
INSERT INTO Persona (nombre_p, cantidad, precio, pais, rol_id, profesion)
VALUES 
('Leche', 20, 2500.00, 'Colombia', 1, 'Distribuidor'),
('Arroz', 50, 1800.00, 'Perú', 2, 'Agricultor'),
('Café', 15, 7500.00, 'Brasil', 3, 'Exportador');

-- Ver estructura
DESCRIBE Persona;
DESCRIBE Roles;

-- Ver datos
SELECT p.id, p.nombre_p, p.cantidad, p.precio, p.pais, r.nombre AS rol, p.profesion
FROM Persona p
INNER JOIN Roles r ON p.rol_id = r.id;