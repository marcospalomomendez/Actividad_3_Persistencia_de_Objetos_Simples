-- 1. INSERT
INSERT INTO productos VALUES (
                                 tipo_producto(1, 'Laptop', 999.99, 10, 'S')
                             );

-- 2. SELECT con método
SELECT p.codigo, p.nombre, p.precio
FROM productos p
WHERE p.esta_disponible() = 'S';

-- 3. UPDATE
UPDATE productos p
SET p.precio = 1099.99
WHERE p.codigo = 1;

-- 4. DELETE
DELETE FROM productos p
WHERE p.stock = 0;