CREATE TABLE IF NOT EXISTS marcaciones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    tipo_marcacion VARCHAR(50) NOT NULL, -- 'Entrada' o 'Salida'
    fecha_hora DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, 
    fe_registro DATETIME DEFAULT CURRENT_TIMESTAMP, -- Fecha y hora de creación del registro
    usr_creacion VARCHAR(63) DEFAULT 'SYSTEM', -- Usuario que creó el registro (puedes cambiar 'SYSTEM' por un valor dinámico en tu DAO)
    estado VARCHAR(15) DEFAULT 'ACTIVO', -- Estado del registro (e.g., Activo, Inactivo, Eliminado)
    fecha_modificacion DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP, -- Fecha y hora de la última modificación
    usr_modificacion VARCHAR(63) DEFAULT 'SYSTEM' -- Usuario que modificó el registro
);