CREATE TYPE tipo_producto AS (
    codigo      INTEGER,
    nombre      VARCHAR(100),
    precio      NUMERIC(10,2),
    stock       INTEGER,
    activo      BOOLEAN
    );

-- Función equivalente al método
CREATE OR REPLACE FUNCTION producto_disponible(p tipo_producto)
RETURNS BOOLEAN AS $$
BEGIN
RETURN p.stock > 0 AND p.activo = true;
END;
$$ LANGUAGE plpgsql;

-- Tabla con columna de tipo compuesto
CREATE TABLE productos (
                           id SERIAL PRIMARY KEY,
                           datos tipo_producto NOT NULL
);

-- Restricción de unicidad en código
CREATE UNIQUE INDEX idx_producto_codigo ON productos (((datos).codigo));
