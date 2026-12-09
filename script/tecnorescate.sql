DROP DATABASE IF EXISTS tecnorescate;
CREATE DATABASE tecnorescate
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE tecnorescate;

CREATE TABLE solicitante (
                             codigo VARCHAR(8) NOT NULL,
                             nombre VARCHAR(100) NOT NULL,
                             correo VARCHAR(120) NOT NULL,

                             CONSTRAINT pk_solicitante PRIMARY KEY (codigo),
                             CONSTRAINT uq_solicitante_correo UNIQUE (correo), -- evita que se guarden correos duplicados
                             CONSTRAINT chk_solicitante_codigo CHECK (codigo REGEXP '^ENT-[0-9]{4}$'), -- Valida que el codigo siga el formato ENT-0001
    CONSTRAINT chk_solicitante_nombre CHECK (TRIM(nombre) <> ''), -- Impide guardar solo espacios vacios
    CONSTRAINT chk_solicitante_correo CHECK (correo LIKE '%_@_%._%') -- Verifica el formato de correo electronico
);

CREATE TABLE orden_recuperacion (
                                    codigo VARCHAR(8) NOT NULL,
                                    descripcion VARCHAR(255) NOT NULL,
                                    cantidad_equipos INT NOT NULL,
                                    estado VARCHAR(20) NOT NULL DEFAULT 'Pendiente',
                                    tipo_orden VARCHAR(25) NOT NULL,
                                    solicitante_codigo VARCHAR(8) NOT NULL,

                                    CONSTRAINT pk_orden_recuperacion PRIMARY KEY (codigo),
                                    CONSTRAINT fk_orden_solicitante FOREIGN KEY (solicitante_codigo) -- Creamos la relacion 1:N con solicitante
                                        REFERENCES solicitante (codigo),

                                    CONSTRAINT chk_orden_codigo CHECK (codigo REGEXP '^REC-[0-9]{4}$'),  -- Valida que el codigo siga el formato REC-0001
    CONSTRAINT chk_orden_descripcion CHECK (TRIM(descripcion) <> ''), -- Evita que se guarde una descripcion vacia o hecha de solo espacios
    CONSTRAINT chk_orden_cantidad CHECK (cantidad_equipos BETWEEN 1 AND 100), -- Restringe la cantidad de equipos de 1 a 100
    CONSTRAINT chk_orden_estado CHECK (estado IN ('Pendiente', 'En proceso', 'Finalizada')), -- Permite insertar o actualizar estado si coinciden con uno de los 3 textos
    CONSTRAINT chk_orden_tipo CHECK (tipo_orden IN ('RecuperacionDisco', 'RecuperacionMemoria')) -- Permite esos 2 nombres de tipo orden
);

CREATE TABLE recuperacion_disco (
                                    codigo VARCHAR(8) NOT NULL,
                                    gigabytes INT NOT NULL,
                                    prioridad VARCHAR(15) NOT NULL,

                                    CONSTRAINT pk_recuperacion_disco PRIMARY KEY (codigo),
                                    CONSTRAINT fk_disco_orden FOREIGN KEY (codigo) -- Creamos la relacion 1:1 con orden_recuperacion
                                        REFERENCES orden_recuperacion (codigo),
                                    CONSTRAINT chk_disco_gigabytes CHECK (gigabytes BETWEEN 1 AND 500), -- Restringe la cantidad de gygabytes de 1 a 500
                                    CONSTRAINT chk_disco_prioridad CHECK (prioridad IN  ('normal', 'urgente')) -- Permite solo usar estas prioridades normal o urgente
);

CREATE TABLE recuperacion_memoria (
                                      codigo VARCHAR(8) NOT NULL,
                                      medio VARCHAR(10) NOT NULL,
                                      entrega VARCHAR(20) NOT NULL,

                                      CONSTRAINT pk_recuperacion_memoria PRIMARY KEY (codigo),
                                      CONSTRAINT fk_memoria_orden FOREIGN KEY (codigo) -- Creamos relacion 1:1 con la tabla orden_recuperacion
                                          REFERENCES orden_recuperacion (codigo),
                                      CONSTRAINT chk_memoria_medio CHECK (medio IN ('USB', 'SD')), -- Permite solo usar estas prioridades
                                      CONSTRAINT chk_memoria_entrega CHECK (entrega IN ('digital', 'copia física')) -- Permite solo usar estas prioridades digital o copia fisica
);

INSERT INTO solicitante (codigo, nombre, correo) VALUES
                                                     ('ENT-0001', 'Camila Rojas', 'camila.rojas@gmail.com'),
                                                     ('ENT-0002', 'matias Tapia', 'matias.tapia@gmail.com'),
                                                     ('ENT-0003', 'Fernanda Soto', 'fernanda.soto@gmail.com');


INSERT INTO orden_recuperacion (codigo, descripcion, cantidad_equipos, estado, tipo_orden, solicitante_codigo) VALUES

                                                                                                                   ('REC-0001', 'SSD NVMe con particion dañada en notebook', 1, 'Pendiente', 'RecuperacionDisco', 'ENT-0001'),
                                                                                                                   ('REC-0002', 'HDD externo con sectores reasignados', 2, 'En proceso', 'RecuperacionDisco', 'ENT-0002'),
                                                                                                                   ('REC-0003', 'Disco mecanico de respaldo sin montaje', 1, 'Finalizada', 'RecuperacionDisco', 'ENT-0003'),


                                                                                                                   ('REC-0004', 'Pendrive USB no reconocido por el sistema', 1, 'Pendiente', 'RecuperacionMemoria', 'ENT-0001'),
                                                                                                                   ('REC-0005', 'Tarjeta SD de camara con archivos borrados', 2, 'En proceso', 'RecuperacionMemoria', 'ENT-0002'),
                                                                                                                   ('REC-0006', 'Memoria USB con sistema de archivos RAW', 1, 'Finalizada', 'RecuperacionMemoria', 'ENT-0003');

INSERT INTO recuperacion_disco (codigo, gigabytes, prioridad) VALUES
                                                                  ('REC-0001', 120, 'urgente'),
                                                                  ('REC-0002', 350, 'normal'),
                                                                  ('REC-0003', 240, 'normal');


INSERT INTO recuperacion_memoria (codigo, medio, entrega) VALUES
                                                              ('REC-0004', 'USB', 'digital'),
                                                              ('REC-0005', 'SD', 'copia física'),
                                                              ('REC-0006', 'USB', 'digital');