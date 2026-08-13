-- Base de datos para el Sistema de Gestión de Empleados
CREATE DATABASE IF NOT EXISTS gestionempleadosdb;
USE gestionempleadosdb;

-- Una sola tabla para ambos tipos de empleado; la columna "tipo" es el
-- discriminador que le dice al DAO qué subclase reconstruir
-- (EmpleadoTiempoCompleto o EmpleadoPorHoras). Los campos que no
-- aplican a un tipo quedan en NULL.
CREATE TABLE IF NOT EXISTS empleado (
    id INT AUTO_INCREMENT PRIMARY KEY,
    tipo VARCHAR(20) NOT NULL,           -- 'Tiempo Completo' o 'Por Horas'
    nombre VARCHAR(100) NOT NULL,
    puesto VARCHAR(100) NOT NULL,
    salario_base DOUBLE NOT NULL,
    bono DOUBLE NULL,                    -- solo para 'Tiempo Completo'
    horas_trabajadas INT NULL,           -- solo para 'Por Horas'
    pago_por_hora DOUBLE NULL            -- solo para 'Por Horas'
);

-- datos de prueba
INSERT INTO empleado (tipo, nombre, puesto, salario_base, bono, horas_trabajadas, pago_por_hora) VALUES
('Tiempo Completo', 'Ana López', 'Analista de Sistemas', 12000, 1500, NULL, NULL),
('Tiempo Completo', 'Carlos Ruiz', 'Gerente de Ventas', 18000, 3000, NULL, NULL),
('Por Horas', 'Marta Díaz', 'Soporte Técnico', 0, NULL, 80, 120),
('Por Horas', 'Jorge Pérez', 'Diseñador Freelance', 0, NULL, 40, 250);
