-- Tarea 10: tabla Cotizacion
CREATE DATABASE IF NOT EXISTS sistemas CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE sistemas;

CREATE TABLE IF NOT EXISTS cotizacion (
    idCotizacion  INT         NOT NULL AUTO_INCREMENT,
    numCotizacion VARCHAR(15) NOT NULL,
    descripcion   VARCHAR(50) NOT NULL,
    precio        FLOAT       NOT NULL,
    porcentaje    FLOAT       NOT NULL,
    plazos        INT         NOT NULL,
    fecha         DATE        NULL DEFAULT NULL,
    status        INT         NULL DEFAULT NULL,
    PRIMARY KEY (idCotizacion)
) ENGINE = InnoDB;


USE sistemas;
INSERT INTO cotizacion (numCotizacion, descripcion, precio, porcentaje, plazos, fecha, status) VALUES
('COT-001', 'Auto Toyota Corolla', 350000, 20, 12, '2025-11-20', 0),
('COT-002', 'Camion Volvo FH16', 950000, 30, 36, '2025-11-21', 0),
('COT-003', 'Auto Nissan Versa', 280000, 10, 24, '2025-11-22', 1);



SELECT * FROM sistemas.cotizacion;