-- 1. INSERT
INSERT INTO productos (datos) VALUES (
                                         ROW(1, 'Laptop', 999.99, 10, true)::tipo_producto
                                     );

-- 2. SELECT con función
SELECT (datos).codigo, (datos).nombre, (datos).precio
FROM productos
WHERE producto_disponible(datos) = true;

-- 3. UPDATE
UPDATE productos
SET datos.precio = 1099.99
WHERE (datos).codigo = 1;

-- 4. DELETE
DELETE FROM productos
WHERE (datos).stock = 0;