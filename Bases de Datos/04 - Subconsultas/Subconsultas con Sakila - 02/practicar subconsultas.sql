use sakila;

## 1. CONSULTAS PREPARANDO UN RESULTADO INTERMEDIO CON WITH

# Variante con pista. Muestra los actores que han participado en al menos 40 películas y el recuento de cada uno.

-- Sacamos cada actor y el conteo de sus películas
SELECT actor_id, COUNT(film_id)
FROM film_actor
GROUP BY actor_id;

-- Metemos la consulta anterior en un WITH
WITH film_count AS (
	SELECT actor_id, COUNT(film_id) AS total_peliculas
	FROM film_actor
	GROUP BY actor_id
)
SELECT first_name, last_name, total_peliculas
FROM film_count fc
	JOIN actor a USING (actor_id)
WHERE fc.total_peliculas >= 40
ORDER BY fc.total_peliculas DESC;

# Reto autónomo. Muestra el nombre, el apellido y el número de alquileres de los clientes que han realizado
# al menos 30 alquileres. Usa una CTE que devuelva una fila por cliente con alquileres.
# Comprueba. Un cliente con exactamente 30 alquileres debe aparecer una sola vez.

-- Sacamos los clientes y sus alquileres
SELECT customer_id, COUNT(rental_id)
FROM rental
GROUP BY customer_id;

-- La consulta anterior la metemos en un WITH
WITH rental_count AS (
	SELECT customer_id, COUNT(rental_id) AS total_alquileres
	FROM rental
	GROUP BY customer_id
)
SELECT first_name, last_name, total_alquileres
FROM rental_count
	JOIN customer USING (customer_id)
WHERE total_alquileres >= 30
ORDER BY total_alquileres DESC;

## 2 SUBCONSULTAS EN LA CLÁUSULA WHERE

## 2.1. DEVUELVEN UN ÚNICO VALOR ( "WHERE(...) </=/> (subconsulta)" / WITH) 

# Variante con pista. Muestra el título y la duración de las películas que duran exactamente lo mismo que la
# película más corta del catálogo.
# Pista. Cambia la función de agregado y el operador de comparación. La duración mínima
# puede estar compartida por varias películas.

-- Sacamos la duración más corta del catálogo
SELECT MIN(length)
FROM film;

-- Lo metemos en un WHERE
SELECT title, length
FROM film
WHERE length = (
	SELECT MIN(length)
	FROM film
);

-- La misma con WITH (se le asigna un nombre a lo que nos interesa sacar paraa posteriormente en el WHERE llamarlo usando la tabla)
WITH duracion_mas_corta AS (
	SELECT MIN(length) AS menor_duracion
	FROM film
)
SELECT title, length
FROM film
WHERE length = (SELECT menor_duracion FROM duracion_mas_corta);

# Reto autónomo. Muestra el título y el coste de reemplazo de las películas cuyo coste supera la media de
# las películas con clasificación ’PG’. La comparación se aplica a todo el catálogo, sea cual
# sea la clasificación de cada película.
# Comprueba. Si cambia el grupo que sirve para calcular la media, ¿qué parte de tu
# consulta tendrías que modificar?

-- Sacamos la media del coste de remplazo de las películas con clasificación 'PG'
SELECT AVG(replacement_cost) AS media_coste_remplazamiento
FROM film
WHERE rating = 'PG';

-- Lo metemos en un WHERE dado que devuelve un único valor
SELECT title, replacement_cost
FROM film
WHERE replacement_cost > (
	SELECT AVG(replacement_cost) AS media_coste_remplazamiento
	FROM film
	WHERE rating = 'PG'
);

-- La misma con WITH (se le asigna un nombre a lo que nos interesa sacar paraa posteriormente en el WHERE llamarlo usando la tabla)
WITH media_coste_remplazamiento AS (
	SELECT AVG(replacement_cost) AS media_coste_remplazamiento_peliculas_PG
	FROM film
	WHERE rating = 'PG'
)
SELECT title, replacement_cost
FROM film
WHERE replacement_cost > (SELECT media_coste_remplazamiento_peliculas_PG FROM media_coste_remplazamiento);

## 2.2. DEVUELVEN UNA LISTA/TABLA ( "WHERE (...) IN (subconsulta)" )

# Variante con pista. Muestra los títulos de las películas que pertenecen a ’Children’ o a ’Family’.
# Pista. Amplía la condición sobre el nombre de la categoría en la consulta interna. Mantén
# la lista de identificadores de películas como resultado intermedio.

-- Sacamos los ID de las peliculas que pertenecen a ’Children’ o a ’Family’.
SELECT film_id
FROM category
	JOIN film_category USING (category_id)
WHERE name = 'Children' OR name = 'Family';

-- Lo metemos en un WHERE IN dado que devuelve una lista/tabla
SELECT title
FROM film WHERE film_id IN (
	SELECT film_id
	FROM category
		JOIN film_category USING (category_id)
	WHERE name = 'Children' OR name = 'Family'
);

-- La misma con WITH
WITH id_peliculas_children_o_family AS (
	SELECT film_id
	FROM category
		JOIN film_category USING (category_id)
	WHERE name = 'Children' OR name = 'Family'
)
SELECT title
FROM film
	JOIN id_peliculas_children_o_family USING (film_id);
    
# Reto autónomo. Muestra el nombre y el apellido de los actores que han participado en alguna película de
# más de 120 minutos de la categoría ’Family’. Usa IN para comprobar la pertenencia a
# la lista de actores.
# Comprueba. Si un actor ha participado en dos películas que cumplen ambas condiciones,
# ¿cuántas veces debe aparecer su fila?

-- Sacamos las peliculas de la categoría 'Family' con más de 120 minutos.
SELECT film_id
FROM film
	JOIN film_category USING (film_id)
    JOIN category USING (category_id)
WHERE name = 'Family' AND length > 120
GROUP BY film_id;

-- Sacamos el listado de actores que han participado en alguna película de la categoría 'Family' con más de 120 minutos.
SELECT actor_id
FROM film_actor
	JOIN film USING (film_id)
    JOIN film_category USING (film_id)
WHERE category_id IN (
	SELECT film_id
	FROM film
		JOIN film_category USING (film_id)
		JOIN category USING (category_id)
	WHERE name = 'Family' AND length > 120
);

-- Lo metemos en WHERE concatenados uniendo por información.
SELECT first_name, last_name
FROM actor
WHERE actor_id IN (
	SELECT actor_id
	FROM film_actor
		JOIN film USING (film_id)
	WHERE film_id IN (
		SELECT film_id
		FROM film
			JOIN film_category USING (film_id)
			JOIN category USING (category_id)
		WHERE name = 'Family' AND length > 120
	)
);

-- La misma con WITH
WITH peliculas_family_con_mas_de_120_minutos AS (
	SELECT film_id
	FROM film
		JOIN film_category USING (film_id)
		JOIN category USING (category_id)
	WHERE name = 'Family' AND length > 120
)
SELECT first_name, last_name
FROM actor
WHERE actor_id IN (
	SELECT actor_id 
    FROM film_actor
    WHERE film_id IN (
		SELECT film_id
        FROM peliculas_family_con_mas_de_120_minutos
    )
);

## 3. SUBCONSULTAS CORRELACIONADAS

## 3.1 Existencia y ausencia con EXISTS y NOT EXISTS

# Variante con pista. Muestra los clientes que no tienen ningún alquiler registrado el 1 de julio de 2005.
# Pista. Conserva la condición que conecta ambas tablas, limita las fechas dentro de la
# subconsulta y cambia la comprobación de existencia. 

-- Sacamos clientes con alquileres registrados el 1 de julio de 2005
SELECT customer_id
FROM customer 
	JOIN rental USING (customer_id)
WHERE rental_date = '2005-07-01';

-- Lo metemos en un NOT EXISTS en el WHERE
SELECT first_name, last_name
FROM customer c
WHERE NOT EXISTS (
	SELECT *
	FROM rental r
	WHERE r.customer_id = c.customer_id
		AND rental_date >= '2005-07-01 00:00:00' 
        AND rental_date < '2005-07-02 00:00:00'
);

-- La misma con WITH
WITH clientes_con_alquileres_en_1_julio_2005 AS (
	SELECT customer_id
	FROM customer 
		JOIN rental USING (customer_id)
	WHERE rental_date = '2005-07-01'
)
SELECT first_name, last_name
FROM customer c
WHERE NOT EXISTS (
	SELECT *
	FROM rental r
	WHERE r.customer_id = c.customer_id
		AND rental_date >= '2005-07-01 00:00:00' 
        AND rental_date < '2005-07-02 00:00:00'
);

## 3.2. Más ejemplos de correlación paso a paso

# Ejemplo 1. Películas nunca alquiladas, paso a paso

-- Sacamos las películas
SELECT film_id, title 
FROM film f;

-- Sacamos los alquileres que hay (irá dentor de un WHERE NOT EXISTS)
SELECT *
FROM inventory i
	JOIN rental USING (inventory_id)
    WHERE i.film_id = 1; -- Después el 1 lo sustituyo por el film_id de la tabla interior

-- Unimos las dos consultas
SELECT film_id, title
FROM film f
WHERE NOT EXISTS (
	SELECT *
	FROM inventory i
		JOIN rental USING (inventory_id)
    WHERE i.film_id = f.film_id
)
ORDER BY f.title;

-- La misma con WITH (Hay que filtrar en WHERE por film_id IS NULL para que las saque)
WITH peliculas_alquiladas AS (
	SELECT film_id
    FROM inventory i
		JOIN rental r USING (inventory_id)
)
SELECT film_id, title
FROM film f
	LEFT JOIN peliculas_alquiladas pa USING (film_id)
WHERE pa.film_id IS NULL
ORDER BY f.title;

# Ejemplo 2. Actores con alguna película de más de 120 minutos

-- Sacamos los actores
SELECT actor_id, first_name, last_name
FROM actor;

-- Sacamos las películas con duración de más de 120 minutos (irá dentro de un WHERE EXISTS)
SELECT * 
FROM film_actor
	JOIN film USING (film_id)
WHERE length > 120
	AND actor_id = 1; -- Después el 1 lo sustituyo por el actor_id de la tabla interior

-- Unimos las dos consultas
SELECT actor_id, first_name, last_name
FROM actor a
WHERE EXISTS (
	SELECT * 
	FROM film_actor fa
		JOIN film USING (film_id)
	WHERE length > 120
		AND a.actor_id = fa.actor_id
)
ORDER BY actor_id;

-- La misma con WITH
WITH peliculas_con_duracion_mas_de_120_minutos AS (
	SELECT actor_id 
	FROM film_actor
		JOIN film USING (film_id)
	WHERE length > 120
)
SELECT actor_id, first_name, last_name
FROM actor a
WHERE EXISTS (
	SELECT * 
    FROM peliculas_con_duracion_mas_de_120_minutos AS p
    WHERE p.actor_id = a.actor_id
)
ORDER BY actor_id;

## 3.3. Cálculo de un valor por fila en SELECT - Tienen que devolver un único valor (no se puede agrupar dentro de ellas)

# Ejemplo 1. Número de alquileres por película

-- Sacamos el numero de alquileres
SELECT COUNT(*)
FROM rental
	JOIN inventory AS i USING (inventory_id)
WHERE i.film_id = 1; -- Después el 1 lo sustituyo por el film_id de la tabla exterior

-- Metemos la consulta en el SELECT
SELECT title, (SELECT COUNT(*)
			   FROM rental
				  JOIN inventory AS i USING (inventory_id)
			   WHERE f.film_id = i.film_id
			  ) AS total_alquileres
FROM film AS f
GROUP BY film_id;

-- La misma con WITH
WITH total_alquileres AS (
	SELECT film_id, COUNT(*) AS alquileres
	FROM rental
		LEFT JOIN inventory AS i USING (inventory_id)
	GROUP BY film_id
)
SELECT title, COALESCE(alquileres, 0) AS numero_alquileres
FROM film AS f
	LEFT JOIN total_alquileres USING (film_id);
    
# Ejemplo 2. Importe pagado por cada cliente

-- Sacamos el importe pagado total
SELECT SUM(amount)
FROM payment p
WHERE p.customer_id = 1;

-- Metemos la consulta en el SELECT
SELECT first_name, last_name, (SELECT SUM(amount)
							   FROM payment p
							   WHERE c.customer_id = p.customer_id
                               ) AS importe_pagado
FROM customer c;

-- La misma con WITH
WITH importe_total_pagado AS (
	SELECT customer_id, SUM(amount) AS importe_pagado
	FROM payment p
    GROUP BY customer_id
)
SELECT first_name, last_name, importe_pagado
FROM customer c
	JOIN importe_total_pagado USING (customer_id);

# Variante con pista. Muestra cada película junto con el número de copias que tiene en inventario.
# Pista. Mantén la referencia a la película exterior. Dentro solo necesitas la tabla que
# contiene las copias.

-- Sacamos las copias
SELECT COUNT(inventory_id)
FROM inventory;

-- Metemos la consulta en el SELECT
SELECT title, (SELECT COUNT(inventory_id)
			   FROM inventory i
               WHERE i.film_id = f.film_id
			  ) AS copias_totales
FROM film f
	LEFT JOIN inventory i USING (film_id)
GROUP BY film_id;

-- La misma con WITH
WITH copias_totales AS (
	SELECT film_id, COUNT(inventory_id) AS copias
	FROM inventory i
    GROUP BY film_id
)
SELECT title, COALESCE(copias, 0)
FROM film
	LEFT JOIN copias_totales USING (film_id);
    
# Reto autónomo. Muestra el identificador, el nombre y el apellido de cada actor, junto con la duración
# de la película más larga en la que haya participado. Si un actor no tiene películas, debe
# aparecer con NULL en la columna calculada.
# Comprueba. Si dos películas de un mismo actor comparten la duración máxima, la
# consulta exterior debe seguir devolviendo una sola fila para ese actor.

-- Sacamos la película más larga
SELECT MAX(length)
FROM film;

-- Metemos la consulta en el SELECT
SELECT actor_id, first_name, last_name, (SELECT MAX(length)
										 FROM film f
											LEFT JOIN film_actor fa USING(film_id)
                                         WHERE a.actor_id = fa.actor_id
                                        ) AS duracion_pelicula_mas_larga
FROM actor a
GROUP BY actor_id;

-- La misma con WITH
WITH pelicula_mas_larga AS (
	SELECT actor_id, MAX(length) AS duracion_pelicula_mas_larga
	FROM film
		JOIN film_actor USING (film_id)
    GROUP BY actor_id
)
SELECT actor_id, first_name, last_name, duracion_pelicula_mas_larga
FROM actor
    JOIN pelicula_mas_larga USING (actor_id)
ORDER BY actor_id;

## 4. Subconsultas en la cláusula FROM (tablas derivadas) - SIEMPRE NECESITAN UN ALIAS

# Ejemplo 1. Recuento de películas por categoría. Mostrar las categorías que contienen más de 65 películas y el número de
# películas de cada una.

-- Sacamos el recuento por categoria
SELECT category_id, COUNT(*) AS conteo
FROM film_category
GROUP BY category_id;

-- Metemos la consulta en un FROM
SELECT category_id, name, conteo
FROM (SELECT category_id, COUNT(*) AS conteo
	  FROM film_category
	  GROUP BY category_id
) AS recuento_por_categoria
	JOIN category USING (category_id)
WHERE recuento_por_categoria.conteo > 65
ORDER BY conteo DESC, name;

-- La misma con un WITH
WITH recuento_por_categoria AS (
	SELECT category_id, COUNT(*) AS conteo
	FROM film_category
	GROUP BY category_id
)
SELECT name, conteo
FROM category
	JOIN recuento_por_categoria USING (category_id)
WHERE recuento_por_categoria.conteo > 65
ORDER BY conteo DESC, name;

# Variante con pista. Muestra el nombre de los actores que han participado en al menos 30 películas, junto
# con su recuento.
# Pista. Empieza agrupando film_actor por actor. Añade el nombre a partir del identificador que devuelve la tabla derivada.

-- Sacamos los actores y sus peliculas
SELECT actor_id, COUNT(*) AS num_peliculas
FROM film_actor
GROUP BY actor_id;

-- Metemos la consulta en un FROM
SELECT actor_id, first_name, last_name, num_peliculas
FROM actor 
	JOIN (
		SELECT actor_id, COUNT(*) AS num_peliculas
		FROM film_actor
		GROUP BY actor_id
	) AS actores_y_peliculas USING (actor_id)
WHERE num_peliculas >= 30
ORDER BY num_peliculas DESC, actor_id;

-- La misma con WITH
WITH actores_y_peliculas AS (
	SELECT actor_id, COUNT(*) AS num_peliculas
	FROM film_actor
	GROUP BY actor_id
)
SELECT actor_id, first_name, last_name, num_peliculas
FROM actor
	JOIN actores_y_peliculas USING (actor_id)
WHERE num_peliculas >= 30
ORDER BY num_peliculas DESC, actor_id;

# Reto autónomo. Muestra el título y el recuento de las películas que tienen más de tres copias en la tienda
# 1. El resultado intermedio debe tener una fila por película con copias en esa tienda.
# Comprueba. Una película con tres copias en la tienda 1 y cuatro en la tienda 2 debe
# quedar fuera.

-- Sacamos las peliculas y sus copias en tienda 1
SELECT film_id, title, COUNT(inventory_id) AS num_copias
FROM film
	JOIN inventory USING (film_id) -- En este caso no uso LEFT JOIN porque el WHERE se lo carga, por lo que no tiene sentido.
WHERE store_id = 1
GROUP BY film_id;

-- Metemos la consulta en un FROM
SELECT title, num_copias
FROM (
	SELECT film_id, title, COUNT(inventory_id) AS num_copias
	FROM film
		JOIN inventory USING (film_id)
	WHERE store_id = 1
	GROUP BY film_id
) AS peliculas_y_copias_tienda_1
WHERE num_copias > 3
ORDER BY num_copias DESC, film_id;

-- La misma con un WITH
WITH peliculas_y_copias_tienda_1 AS (
	SELECT film_id, title, COUNT(inventory_id) AS num_copias
	FROM film
		JOIN inventory USING (film_id) -- En este caso no uso LEFT JOIN porque el WHERE se lo carga, por lo que no tiene sentido.
	WHERE store_id = 1
	GROUP BY film_id
)
SELECT f.title, num_copias
FROM film f
	JOIN peliculas_y_copias_tienda_1 USING (film_id)
WHERE num_copias > 3
ORDER BY num_copias DESC, film_id;

# 4.1 Más ejemplos con tablas derivadas

# Ejemplo 1. Categorías con un recuento por encima de la media

-- Sacamos las categorias y sus peliculas
SELECT category_id, COUNT(*) AS num_peliculas
FROM film_category
GROUP BY category_id;

-- Metemos la consulta en un FROM
SELECT name, num_peliculas
FROM (
	SELECT category_id, COUNT(*) AS num_peliculas
	FROM film_category
	GROUP BY category_id
) AS categorias_y_peliculas
	RIGHT JOIN category USING (category_id)
WHERE num_peliculas > (
	SELECT AVG(num_peliculas) -- Para sacar la media simplemente seleccionamos la media del numero de peliculas de la tabla creada en el FROM de arriba.
    FROM (
		SELECT category_id, COUNT(*) AS num_peliculas
		FROM film_category
		GROUP BY category_id
    ) AS categorias_y_peliculas_2
)
ORDER BY num_peliculas DESC, category_id;

-- La misma con WITH
WITH categorias_y_peliculas AS (
	SELECT category_id, COUNT(*) AS num_peliculas
	FROM film_category
	GROUP BY category_id
)
SELECT name, num_peliculas
FROM category
	LEFT JOIN categorias_y_peliculas USING (category_id)
WHERE num_peliculas > ( -- Para sacar la media simplemente seleccionamos la media del numero de peliculas de la tabla creada en el WITH de arriba.
	SELECT AVG(num_peliculas)
    FROM categorias_y_peliculas
) 
ORDER BY num_peliculas DESC, category_id;