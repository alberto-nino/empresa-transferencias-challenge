CREATE TABLE IF NOT EXISTS empresas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cuit VARCHAR(11) NOT NULL UNIQUE,
    razon_social VARCHAR(255) NOT NULL,
    fecha_adhesion DATETIME NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_empresa_cuit (cuit),
    INDEX idx_empresa_fecha_adhesion (fecha_adhesion)
);

CREATE TABLE IF NOT EXISTS transferencias (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    importe DECIMAL(15,2) NOT NULL,
    empresa_id BIGINT NOT NULL,
    cuenta_debito VARCHAR(50) NOT NULL,
    cuenta_credito VARCHAR(50) NOT NULL,
    fecha_transferencia DATETIME NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    FOREIGN KEY (empresa_id) REFERENCES empresas(id),
    INDEX idx_transferencia_empresa (empresa_id),
    INDEX idx_transferencia_fecha (fecha_transferencia),
    INDEX idx_transferencia_empresa_fecha (empresa_id, fecha_transferencia)
);