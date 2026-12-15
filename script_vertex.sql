-- Script de referencia para VERTEX (MySQL).
-- La aplicación actual guarda los datos en memoria (como el proyecto base);
-- este script documenta el modelo de datos por si se conecta a una base real.
CREATE DATABASE IF NOT EXISTS vertex;
USE vertex;

CREATE TABLE IF NOT EXISTS proveedor (
    rut      VARCHAR(12)  NOT NULL PRIMARY KEY,
    nombre   VARCHAR(80)  NOT NULL,
    telefono VARCHAR(15)  NOT NULL,
    empresa  VARCHAR(80)  NOT NULL
);

CREATE TABLE IF NOT EXISTS prenda (
    codigo         CHAR(8)        NOT NULL PRIMARY KEY,          -- ROP-0001
    nombre         VARCHAR(80)    NOT NULL,
    marca          VARCHAR(50)    NOT NULL,
    color          VARCHAR(30)    NOT NULL,
    talla          ENUM('XS','S','M','L','XL','XXL') NOT NULL,
    precio_base    DECIMAL(10,0)  NOT NULL CHECK (precio_base > 0),
    fecha_ingreso  DATE           NOT NULL,
    estado         ENUM('DISPONIBLE','RESERVADO','VENDIDO') NOT NULL DEFAULT 'DISPONIBLE',
    tipo           ENUM('Polera','Pantalón','Short','Polerón','Chaqueta') NOT NULL,
    rut_proveedor  VARCHAR(12)    NOT NULL,
    -- datos propios de cada tipo (solo se usan los que corresponden al tipo)
    manga          VARCHAR(20) NULL,   -- Polera
    material       VARCHAR(20) NULL,   -- Polera
    corte          VARCHAR(20) NULL,   -- Pantalón / Short
    cintura        VARCHAR(20) NULL,   -- Pantalón
    largo          VARCHAR(20) NULL,   -- Short
    diseno         VARCHAR(20) NULL,   -- Polerón
    bolsillo       VARCHAR(20) NULL,   -- Polerón
    cierre         VARCHAR(20) NULL,   -- Chaqueta
    impermeable    BOOLEAN     NULL,   -- Chaqueta
    FOREIGN KEY (rut_proveedor) REFERENCES proveedor(rut)
);
