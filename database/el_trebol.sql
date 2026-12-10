CREATE DATABASE IF NOT EXISTS el_trebol
DEFAULT CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE el_trebol;

CREATE TABLE cliente (
                         rut VARCHAR(10) PRIMARY KEY,
                         nombre_completo VARCHAR(100) NOT NULL,
                         telefono CHAR(9) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE producto (
                          codigo CHAR(6) PRIMARY KEY,
                          nombre VARCHAR(100) NOT NULL,
                          costo_base INT NOT NULL,
                          cantidad INT NOT NULL,
                          estado VARCHAR(20) NOT NULL,
                          tipo_producto VARCHAR(10) NOT NULL,
                          rut_cliente VARCHAR(10) NOT NULL,

                          CHECK (costo_base BETWEEN 100 AND 50000),
                          CHECK (cantidad BETWEEN 1 AND 100),
                          CHECK (estado IN ('En caja', 'Pagado', 'Retirado')),
                          CHECK (tipo_producto IN ('ASEO', 'BEBIDA')),

                          FOREIGN KEY (rut_cliente)
                              REFERENCES cliente(rut)
) ENGINE=InnoDB;

CREATE TABLE producto_aseo (
                               codigo CHAR(6) PRIMARY KEY,
                               tipo VARCHAR(30) NOT NULL,
                               formato VARCHAR(20) NOT NULL,

                               CHECK (tipo IN (
                                               'Detergente', 'Cloro', 'Lavaloza',
                                               'Desinfectante', 'Accesorios'
                                   )),

                               CHECK (formato IN (
                                                  'Liquido', 'Polvo', 'Barra', 'Aerosol'
                                   )),

                               FOREIGN KEY (codigo)
                                   REFERENCES producto(codigo)
                                   ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE bebida (
                        codigo CHAR(6) PRIMARY KEY,
                        contenido_neto INT NOT NULL,
                        sabor VARCHAR(20) NOT NULL,

                        CHECK (contenido_neto IN (500, 1500, 2000, 3000)),

                        CHECK (sabor IN (
                                         'Cola', 'Piña', 'Limon', 'Papaya'
                            )),

                        FOREIGN KEY (codigo)
                            REFERENCES producto(codigo)
                            ON DELETE CASCADE
) ENGINE=InnoDB;

INSERT INTO cliente
(rut, nombre_completo, telefono)
VALUES
('12345678-5', 'Cliente de prueba', '912345678');

INSERT INTO producto
(codigo, nombre, costo_base, cantidad,
 estado, tipo_producto, rut_cliente)
VALUES
    ('ASE105', 'Desinfectante', 1000, 6,
     'En caja', 'ASEO', '12345678-5'),

    ('BEB204', 'Bebida Cola', 1000, 2,
     'En caja', 'BEBIDA', '12345678-5');

INSERT INTO producto_aseo
(codigo, tipo, formato)
VALUES
    ('ASE105', 'Desinfectante', 'Aerosol');

INSERT INTO bebida
(codigo, contenido_neto, sabor)
VALUES
    ('BEB204', 1500, 'Cola');