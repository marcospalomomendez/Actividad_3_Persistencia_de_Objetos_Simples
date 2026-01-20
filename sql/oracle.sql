CREATE OR REPLACE TYPE tipo_producto AS OBJECT (
	codigo NUMBER,
	nombre VARCHAR2(100),
	precio NUMBER(10,2),
	stock NUMBER,
	activo CHAR(1)

	MEMBER FUNCTION esta_disponible RETURN CHAR

);

CRAETE OR REPLACE TYPE BODY tipo_producto AS MEMBER FUNCTION esta_disponible RETURN CHAR IS

BEGIN
		IF SELF.stock > 0 AND SELF.activo = 'S' THEN
			RETURN 'S';
ELSE;
RETURN 'N';
END IF;
END;
END;

CREATE TABLE productos OF tipo_producto (
                                            codigo PRIMARY KEY,
                                            nombre NOT NULL
);
