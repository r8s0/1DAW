## Examen de consultas y subconsultas

# En cada ejercicio utiliza al menos una composición externa (LEFT JOIN o RIGHT JOIN) en la consulta principal o en una subconsulta. Debe resolver el caso indicado de filas sin correspondencia. Basta con una por ejercicio, aunque tenga varios apartados.
# En las consultas 1 a 4, escribe una sentencia MySQL por apartado. A partir del apartado b),
# integra la consulta anterior del mismo ejercicio como subconsulta. Adáptala cuando se indique.
# No copies los valores obtenidos al ejecutarla.
# Resuelve también la consulta 5 en una sola sentencia MySQL. El examen suma 10 puntos.

-- Consulta 1 · 2 puntos

-- a) 0,75 p. Obtén el film_id de cada película con diez o más actores distintos. Cuenta el reparto
-- del catálogo, aunque la película no tenga copias. 
SELECT film_id, COUNT(DISTINCT actor_id) AS num_actores
FROM film_actor
	RIGHT JOIN film USING (film_id)
	RIGHT JOIN inventory USING (film_id)
GROUP BY film_id
HAVING COUNT(DISTINCT actor_id) >= 10;

-- b) 1,25 p. Utiliza el apartado a) para obtener los clientes que nunca hayan alquilado ninguna
-- de esas películas. Incluye tanto a quienes solo hayan alquilado otras películas como a quienes no hayan realizado ningún alquiler. Considera todas las tiendas y los alquileres devueltos o
-- pendientes. Muestra customer_id, first_name y last_name una sola vez por cliente. Ordena por
-- last_name, first_name y customer_id.
WITH peliculas_con_10_o_mas_actores AS (
	SELECT film_id, COUNT(DISTINCT actor_id) AS num_actores
	FROM film_actor
		RIGHT JOIN film USING (film_id)
		RIGHT JOIN inventory USING (film_id)
	GROUP BY film_id
	HAVING COUNT(DISTINCT actor_id) >= 10
)
SELECT customer_id, first_name, last_name
FROM customer
	JOIN rental USING (customer_id)
    JOIN inventory USING (inventory_id)
    JOIN peliculas_con_10_o_mas_actores USING (film_id)
GROUP BY customer_id
ORDER BY last_name, first_name, customer_id; -- Estos son los que si han alquilado alguna de esas películas, por lo que al haber 599 clientes, los que no han alquilado alguna de estas son 181 clientes, pero no se como demostrarlo con la consulta del apartado a).


-- Consulta 2 · 2 puntos

-- a) 0,75 p. Muestra actor_id y numero_peliculas para cada actor. Cuenta las películas distintas
-- en las que interviene e incluye con cero a quienes no tengan ninguna. 
SELECT actor_id, COUNT(film_id) AS numero_peliculas -- No hace falta poner DISTINCT porque el film_id es distinto en cada una de las películas.
FROM actor
	LEFT JOIN film_actor USING (actor_id)
GROUP BY actor_id;

-- b) 1,25 p. Usa el resultado anterior como tabla de partida. Construye la distribución de actores según el número de películas distintas en las que intervienen. Muestra numero_peliculas y
-- numero_actores, con una fila por cada cantidad que tenga al menos un actor registrado. Incluye
-- a los actores sin películas con valor cero y cuenta cada título una vez por actor, tenga o no copias y alquileres. Si no existen actores, el resultado estará vacío. Ordena por numero_peliculas
-- ascendente.
WITH actor_y_sus_peliculas AS (
SELECT actor_id, COUNT(film_id) AS numero_peliculas
	FROM actor
    LEFT JOIN film_actor USING (actor_id)
GROUP BY actor_id
)
SELECT numero_peliculas, COUNT(actor_id) AS numero_actores
FROM actor
	LEFT JOIN actor_y_sus_peliculas USING (actor_id)
GROUP BY numero_peliculas
HAVING numero_actores >= 1
ORDER BY numero_peliculas ASC;

## Consulta 3 · 2 puntos

-- a) 0,50 p. Calcula en una única fila la media de los importes positivos de todos los pagos, incluidos los que no estén vinculados a un alquiler. Llama al resultado media_positivos. No redondees. 
SELECT AVG(amount) AS media_positivos
FROM payment
WHERE amount > 0;

-- b) 1,50 p. Usa la media anterior como referencia. Obtén los pagos cuyo amount sea estrictamente superior al importe medio de los pagos positivos de todo el sistema. La referencia incluye únicamente pagos con amount mayor que cero, estén o no vinculados a un alquiler. Si no
-- hay pagos positivos, no muestres filas. Muestra payment_id, customer_id, amount, payment_date
-- y la fecha del alquiler (rental_date). Conserva los pagos sin alquiler y muestra NULL en esa fecha. Devuelve una fila por pago. Ordena por amount descendente y payment_id ascendente. No
-- redondees antes de comparar.
SELECT payment_id, p.customer_id, amount, payment_date, rental_date
FROM payment p
	LEFT JOIN rental USING (rental_id)
WHERE amount > (
	SELECT AVG(amount) AS media_positivos
	FROM payment
	WHERE amount > 0
)
ORDER BY amount DESC, payment_id ASC;

## Consulta 4 · 2 puntos

-- a) 0,25 p. Obtén el category_id de la/s categoría/s a la/s que pertenece la película con film_id
-- igual a 1. El resultado puede contener una sola fila.
SELECT category_id
FROM film_category
WHERE film_id = 1;

-- b) 0,75 p. Utiliza el resultado del apartado a) para calcular la duración media de las películas
-- que compartan al menos una categoría con la película 1. Incluye la propia película 1 si tiene
-- categoría. Cuenta cada película una sola vez. Ignora duraciones nulas y no redondees. 
SELECT AVG(length)
FROM film f
	JOIN film_category USING (film_id)
WHERE category_id IN ( -- También se podría hacer la trampa igualando category_id a 6.
	SELECT category_id
	FROM film_category fc
	WHERE fc.film_id = f.film_id
);

-- c) 1,00 p. Adapta el cálculo anterior para que la referencia dependa de cada película en lugar de la película 1. Obtén las películas cuya duración sea estrictamente superior a la duración
-- media del conjunto de títulos distintos que compartan al menos una categoría con ellas. La
-- película examinada también participa en su referencia si tiene categoría. Cuenta cada película
-- una sola vez, con independencia del número de categorías compartidas, copias o alquileres. Ignora duraciones nulas al calcular la media y excluye del resultado películas con duración nula
-- o sin categoría; si no hay ninguna duración conocida de referencia, no se cumple la comparación. Muestra film_id, title, length y el número total de copias en inventario de todas las
-- tiendas (copias). Devuelve una fila por película e incluye con cero las que no tengan copias. No
-- redondees antes de comparar. Ordena por length descendente y film_id ascendente.
SELECT film_id, title, length, COUNT(inventory_id) AS numero_total_copias
FROM inventory
	RIGHT JOIN film f USING (film_id)
	RIGHT JOIN film_category USING (film_id)
WHERE category_id IN ( -- También se podría hacer la trampa igualando category_id a 6.
	SELECT category_id
	FROM film_category fc
	WHERE fc.film_id = f.film_id
) AND length > (
	SELECT AVG(length)
	FROM film f2
		JOIN film_category fc2 USING (film_id)
	WHERE category_id IN ( -- También se podría hacer la trampa igualando category_id a 6.
		SELECT category_id
		FROM film_category
		WHERE f2.film_id = film_id
	)
)
GROUP BY film_id
ORDER BY length DESC, film_id ASC;

## Consulta 5 · 2 puntos

-- Utiliza al menos una subconsulta. Puedes definir una expresión de tabla común con WITH. Obtén los clientes que hayan alquilado al menos una película de cada categoría que tenga 65 o
-- más películas distintas en el catálogo. Para cubrir una categoría basta un título, alquilado en
-- cualquier tienda y tanto si se devolvió como si está pendiente. Las repeticiones no compensan
-- la falta de una categoría; una película de varias categorías puede cubrirlas todas. El tamaño de
-- cada categoría se calcula con todos sus títulos, incluso sin copias. Si ninguna categoría alcanza ese mínimo, no muestres clientes. Muestra customer_id, first_name, last_name y pendientes.
-- Cuenta todos los alquileres sin devolver del cliente, de cualquier categoría y tienda. Incluye
-- con cero a quienes no tengan ninguno pendiente. Devuelve una fila por cliente y ordena por
-- customer_id.

-- Saco los clientes que hayan alquilado al menos una película
SELECT customer_id
FROM customer
	JOIN rental USING (customer_id)
GROUP BY customer_id;

-- Saco categorías con 65 o más películas distintas en el catálogo
SELECT category_id, name, COUNT(film_id) AS num_peliculas
FROM category
	JOIN film_category USING (category_id)
GROUP BY category_id
HAVING num_peliculas >= 65;

-- Hago la subconsulta con un WITH
WITH clientes_con_alquileres AS (
	SELECT customer_id, first_name, last_name
	FROM customer
		JOIN rental USING (customer_id)
	GROUP BY customer_id
)
SELECT customer_id, first_name, last_name, COUNT(return_date) AS pendientes
FROM clientes_con_alquileres 
	LEFT JOIN rental USING (customer_id)
    LEFT JOIN inventory USING (inventory_id)
    LEFT JOIN film_category USING (film_id)
	LEFT JOIN category USING (category_id)
WHERE category_id IN (
	SELECT category_id
	FROM film_category
	GROUP BY category_id
    HAVING COUNT(film_id) >= 65
)
GROUP BY customer_id
ORDER BY customer_id; -- En esta subconsulta me devuelve todos los clientes, y pendientes devuelve la cantidad de alquileres y no los pendientes.

-- Otra solucion
WITH categorias_especiales AS (
	SELECT category_id, name, COUNT(film_id) AS num_peliculas
	FROM category
		JOIN film_category USING (category_id)
	GROUP BY category_id
	HAVING num_peliculas >= 65
), peliculas_de_esas_categorias AS (
	SELECT film_id
	FROM film_category WHERE category_id IN (
		SELECT category_id
		FROM categorias_especiales
	)
)
SELECT customer_id, first_name, last_name, COUNT(*) AS pendientes
FROM customer
	JOIN rental USING (customer_id)
    JOIN inventory USING (inventory_id)
WHERE film_id IN (
	SELECT film_id 
    FROM peliculas_de_esas_categorias
) AND return_date IS NULL
GROUP BY customer_id;