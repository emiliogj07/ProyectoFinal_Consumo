CREATE DATABASE IF NOT EXISTS contador_electrico;
USE contador_electrico;

-- 1. Tabla de Usuarios
CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(120) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    rol ENUM('ADMIN', 'USUARIO') NOT NULL DEFAULT 'USUARIO',
    presupuesto_mensual DECIMAL(10,2) NOT NULL DEFAULT 3000.00,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. Tabla de Electrodomésticos
CREATE TABLE electrodomesticos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    categoria ENUM('CLIMATIZACION', 'LINEA_BLANCA', 'ELECTRONICA') NOT NULL,
    potencia_watts DOUBLE NOT NULL CHECK (potencia_watts > 0),
    horas_uso_diario DOUBLE NOT NULL CHECK (horas_uso_diario >= 0 AND horas_uso_diario <= 24),
    cantidad INT NOT NULL DEFAULT 1 CHECK (cantidad > 0),
    encendido BOOLEAN NOT NULL DEFAULT FALSE,
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE
);

-- 3. Tabla de Tarifas 
CREATE TABLE tarifas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_tramo VARCHAR(60) NOT NULL,
    rango_min DOUBLE NOT NULL,
    rango_max DOUBLE NULL, -- NULL significa "en adelante"
    precio_kwh DECIMAL(10,2) NOT NULL,
    cargo_fijo DECIMAL(10,2) NOT NULL DEFAULT 0.00
);

-- 4. Tabla de Historial de Consumo / Facturas Cerradas
CREATE TABLE registros_consumo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    fecha DATE NOT NULL,
    mes INT NOT NULL,
    anio INT NOT NULL,
    kwh_consumidos DOUBLE NOT NULL,
    costo_calculado DECIMAL(10,2) NOT NULL,
    estado VARCHAR(30) NOT NULL,
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE
);

-- DATOS DE PRUEBA

INSERT INTO usuarios (nombre, correo, password, rol, presupuesto_mensual) VALUES
('Administrador', 'admin@energia.com', 'admin123', 'ADMIN', 5000.00),
('Hogar Demo', 'usuario@energia.com', '123456', 'USUARIO', 3500.00);

INSERT INTO tarifas (nombre_tramo, rango_min, rango_max, precio_kwh, cargo_fijo) VALUES
('Tramo 1 - Base', 0, 200, 6.15, 137.25),
('Tramo 2 - Intermedio', 201, 300, 8.95, 0.00),
('Tramo 3 - Excedente', 301, NULL, 11.40, 0.00);

INSERT INTO electrodomesticos (usuario_id, nombre, categoria, potencia_watts, horas_uso_diario, cantidad, encendido) VALUES
(2, 'Aire Acondicionado Inverter 12k BTU', 'CLIMATIZACION', 1100, 8.0, 1, TRUE),
(2, 'Nevera 18 Pies', 'LINEA_BLANCA', 180, 24.0, 1, TRUE),
(2, 'Smart TV 55"', 'ELECTRONICA', 120, 4.5, 1, FALSE),
(2, 'Laptop / Monitor', 'ELECTRONICA', 150, 6.0, 1, TRUE);