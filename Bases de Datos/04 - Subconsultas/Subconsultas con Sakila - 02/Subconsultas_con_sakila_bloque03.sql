use sakila;
# SUBCONSULTAS CON SAKILA

-- BLOQUE 3 DE SUBCONSULTAS

## Ejercicio 1:

/* Obtén los clientes residentes en países donde exista al menos un cliente registrado cuyo
importe total pagado sea igual o superior a 200. Ese cliente de referencia puede ser
el propio cliente mostrado y puede estar activo o inactivo. Su total incluye todos sus
pagos, también los que no tienen alquiler asociado. La residencia se determina mediante customer.address_id, address.city_id y city.country_id. Muestra customer_id,
first_name, last_name y country, una sola vez por cliente, aunque en su país existan varios
clientes que alcancen 200. El cliente mostrado no necesita tener pagos ni alquileres.
Excluye a quienes no tengan un país identificable. Ordena por country y customer_id. */

-- ID de países donde exista al menos un cliente registrado cuyo
-- importe total pagado sea igual o superior a 200. (subconsulta RESIDENCIA)
SELECT customer.address_id, address.city_id, city.country_id
FROM country 
	RIGHT JOIN city USING (country_id) 
    RIGHT JOIN address USING (city_id) 
    RIGHT JOIN customer USING (address_id)
    RIGHT JOIN payment USING (customer_id)
GROUP BY customer_id
HAVING SUM(amount) >= 200;

-- Solución
WITH residencia AS (SELECT customer.address_id, address.city_id, city.country_id
					FROM country
						RIGHT JOIN city USING (country_id) 
						RIGHT JOIN address USING (city_id) 
						RIGHT JOIN customer USING (address_id)
						RIGHT JOIN payment USING (customer_id))
SELECT customer_id, first_name, last_name, country
FROM payment
	LEFT JOIN customer c USING (customer_id)
	LEFT JOIN residencia r USING (address_id) 
    LEFT JOIN country USING (country_id)
WHERE country_id = 79 OR country_id = 103
GROUP BY customer_id
HAVING SUM(amount) >= 200
ORDER BY country, customer_id;

## Ejercicio 3:

/* Construye la distribución de copias físicas según su número de alquileres. Muestra
numero_alquileres y numero_copias, con una fila por cada cantidad que tenga al menos
una copia. Incluye todas las filas de inventory, asignando cero a las copias nunca alquiladas. Cada rental_id cuenta una vez, esté devuelto o pendiente. Si el inventario está
vacío, el resultado estará vacío. Ordena por numero_alquileres ascendente. */

-- Distribución de copias físicas según su número de alquileres
SELECT inventory_id, COUNT(rental_id)
FROM inventory 
	LEFT JOIN rental USING (inventory_id)
GROUP BY inventory_id;

-- Solución
WITH numero_alquileres_por_inventario AS (SELECT inventory_id, COUNT(rental_id) AS numero_alquileres
										  FROM inventory 
											  LEFT JOIN rental USING (inventory_id)
										  GROUP BY inventory_id)
SELECT numero_alquileres, COUNT(inventory_id) AS numero_copias
FROM numero_alquileres_por_inventario
GROUP BY numero_alquileres
HAVING COUNT(inventory_id) >= 1
ORDER BY numero_alquileres ASC;

## Ejercicio 5:

/* Obtén los clientes que hayan realizado al menos un pago cuyo amount sea igual al mayor importe de pago individual registrado en todo el sistema. Para cada uno muestra
customer_id, first_name, last_name y total_pagado, que debe sumar todos sus pagos,
no solo los de importe máximo, incluidos los que no tienen alquiler asociado. Incluye
todos los clientes empatados en haber abonado ese importe máximo, una vez por cliente. Si no hay pagos, el resultado estará vacío. Ordena por total_pagado descendente y
customer_id ascendente. */

-- Clientes que hayan realizado al menos un pago cuyo amount sea igual al mayor importe de pago individual registrado en todo el sistema
SELECT customer_id
	FROM payment
	WHERE amount = (
		SELECT MAX(amount) 
        FROM payment
	);

-- Mayor importe de pago individual registrado en todo el sistema
SELECT MAX(amount)
FROM payment;

--  Cuyo amount sea igual al mayor importe de pago individual registrado en todo el sistema
WITH clientes_con_pago_maximo AS (
	SELECT customer_id
	FROM payment
	WHERE amount = (
		SELECT MAX(amount) 
        FROM payment
	)
)
SELECT customer_id, first_name, last_name, SUM(amount) AS total_pagado
FROM customer
	JOIN payment USING(customer_id)
WHERE customer_id IN (
	SELECT customer_id
	FROM clientes_con_pago_maximo
)
GROUP BY customer_id
ORDER BY total_pagado DESC, customer_id ASC;

-- Solución 2 (con WHERE IN)
SELECT customer_id, first_name, last_name, SUM(amount) AS total_pagado
FROM customer
	JOIN payment USING(customer_id)
WHERE customer_id IN (
	SELECT customer_id
	FROM payment
		RIGHT JOIN customer USING (customer_id)
	WHERE amount IN (
		SELECT MAX(amount) FROM payment
	)
	GROUP BY customer_id
)
GROUP BY customer_id
ORDER BY total_pagado DESC, customer_id ASC;

## Ejercicio 7:

/* Obtén los alquileres cuya película tenga una duración estrictamente superior a la duración media de los títulos distintos que ha alquilado el cliente de ese alquiler. La referencia
incluye todo el historial del cliente, tanto anterior como posterior al alquiler examinado; el
propio título participa una vez. Cada película de referencia cuenta una sola vez aunque se
haya alquilado repetidamente o en varias tiendas. Ignora las duraciones nulas al calcular
la media y excluye alquileres de películas con duración nula; si no hay ninguna duración
conocida de referencia, no se cumple la comparación. Considera alquileres devueltos o
pendientes. Muestra rental_id, customer_id, film_id, title y length, una fila por alquiler.
Ordena por customer_id y rental_id. */

-- Sacamos los alquileres de las películas
SELECT rental_id, customer_id, film_id, title, length
FROM rental r
	JOIN inventory USING (inventory_id)
    JOIN film f USING (film_id);

-- Sacamos la duración media
SELECT AVG(length)
	FROM film f2;

-- Sacamos las películas distintas alquiladas por el cliente de ese alquiler
SELECT film_id
        FROM rental r2
			JOIN inventory USING (inventory_id)
		WHERE r2.customer_id = 1; -- Después 1 lo sustituyo por el customer_id del rental exterior

-- Unimos todas las consultas anteriores (mediante WHERE y WHERE IN)
SELECT rental_id, customer_id, film_id, title, length
FROM rental r
	JOIN inventory USING (inventory_id)
    JOIN film f USING (film_id)
WHERE length > (
	SELECT AVG(length)
	FROM film f2 
    WHERE film_id IN (
		SELECT film_id
        FROM rental r2
			JOIN inventory USING (inventory_id)
		WHERE r2.customer_id = r.customer_id
	)
)
ORDER BY customer_id, rental_id;