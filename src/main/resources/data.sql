
-- Insertar empresas de ejemplo (una por línea para evitar problemas)
INSERT INTO empresas (cuit, razon_social, fecha_adhesion, created_at, updated_at) VALUES ('20123456789', 'Empresa Ejemplo S.A.', '2024-01-15 10:30:00', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO empresas (cuit, razon_social, fecha_adhesion, created_at, updated_at) VALUES ('30987654321', 'Tecnología Avanzada LTDA', '2024-01-20 14:45:00', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO empresas (cuit, razon_social, fecha_adhesion, created_at, updated_at) VALUES ('27555666777', 'Servicios Financieros S.R.L.', '2024-08-01 09:15:00', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO empresas (cuit, razon_social, fecha_adhesion, created_at, updated_at) VALUES ('20444555666', 'Comercial del Sur S.A.', '2024-08-10 16:20:00', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO empresas (cuit, razon_social, fecha_adhesion, created_at, updated_at) VALUES ('33111222333', 'Industrias del Norte LTDA', '2024-08-15 11:00:00', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Insertar transferencias de ejemplo (una por línea)
-- Transferencias de enero (fuera del último mes)
INSERT INTO transferencias (importe, empresa_id, cuenta_debito, cuenta_credito, fecha_transferencia, created_at, updated_at) VALUES (1500.50, 1, '1234567890123456', '9876543210987654', '2024-01-16 10:30:00', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO transferencias (importe, empresa_id, cuenta_debito, cuenta_credito, fecha_transferencia, created_at, updated_at) VALUES (2750.00, 2, '2345678901234567', '8765432109876543', '2024-01-22 14:15:00', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO transferencias (importe, empresa_id, cuenta_debito, cuenta_credito, fecha_transferencia, created_at, updated_at) VALUES (850.75, 1, '1234567890123456', '7654321098765432', '2024-01-25 16:45:00', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Transferencias recientes (último mes)
INSERT INTO transferencias (importe, empresa_id, cuenta_debito, cuenta_credito, fecha_transferencia, created_at, updated_at) VALUES (3200.00, 3, '3456789012345678', '6543210987654321', '2024-08-02 09:30:00', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO transferencias (importe, empresa_id, cuenta_debito, cuenta_credito, fecha_transferencia, created_at, updated_at) VALUES (1875.25, 4, '4567890123456789', '5432109876543210', '2024-08-12 11:15:00', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO transferencias (importe, empresa_id, cuenta_debito, cuenta_credito, fecha_transferencia, created_at, updated_at) VALUES (4500.00, 5, '5678901234567890', '4321098765432109', '2024-08-16 13:45:00', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO transferencias (importe, empresa_id, cuenta_debito, cuenta_credito, fecha_transferencia, created_at, updated_at) VALUES (990.50, 3, '3456789012345678', '3210987654321098', '2024-08-18 15:20:00', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO transferencias (importe, empresa_id, cuenta_debito, cuenta_credito, fecha_transferencia, created_at, updated_at) VALUES (2100.75, 1, '1234567890123456', '2109876543210987', '2024-08-19 08:10:00', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
