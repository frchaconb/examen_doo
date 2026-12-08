-- Ejecutar desde la sesión raíz después de crear la base de datos.
CREATE USER IF NOT EXISTS 'examen_tr'@'localhost' IDENTIFIED BY 'duoc2026';
GRANT SELECT,INSERT,UPDATE,DELETE ON tecnorescate.* TO 'examen_tr'@'localhost';