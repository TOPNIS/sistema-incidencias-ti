-- Datos iniciales para testing
INSERT INTO INCIDENCIA (ACTIVO, TITULO, DESCRIPCION, CATEGORIA, PRIORIDAD, ESTADO, REPORTADO_POR, UBICACION, FECHA_CREACION, FECHA_ACTUALIZACION)
VALUES
(true, 'Proyector no funciona', 'El proyector de la sala 301 no enciende', 'HARDWARE', 'ALTA', 'ABIERTA', 'Juan Pérez', 'Sala 301', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(true, 'WiFi no funciona', 'La red WiFi está caída en el edificio B', 'RED', 'CRITICA', 'ABIERTA', 'María López', 'Edificio B', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(true, 'Computador lento', 'El computador del laboratorio 5 está muy lento', 'SOFTWARE', 'MEDIA', 'ABIERTA', 'Pedro García', 'Lab 5', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(true, 'Impresora atascada', 'La impresora del piso 2 tiene papel atascado', 'HARDWARE', 'BAJA', 'ABIERTA', 'Carmen Ruiz', 'Piso 2', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(true, 'Acceso denegado', 'No puedo acceder al sistema de notas', 'SOFTWARE', 'ALTA', 'ABIERTA', 'Luis Morales', 'Oficina Admin', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);