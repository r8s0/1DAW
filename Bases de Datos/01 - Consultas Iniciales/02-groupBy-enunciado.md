USE tienda_online;

# CLIENTES
## 1) Número total de clientes
SELECT COUNT(*) AS num_clientes FROM clientes;

## 2) Número de clientes por país
SELECT pais,count(id_cliente) FROM clientes GROUP BY pais;

## 3) Número de clientes registrados por año
SELECT YEAR(fecha_registro), count(id_cliente) AS num_clientes
FROM clientes
GROUP BY YEAR(fecha_registro);

## 4) Número de clientes registrados por mes (todas las fechas)
SELECT MONTH(fecha_registro) AS mes, count(id_cliente) AS num_clientes
FROM clientes
GROUP BY MONTH(fecha_registro);

-- bonus track: num_clientes por mes de cada año.
SELECT YEAR(fecha_registro) AS año, MONTH(fecha_registro) AS mes, count(id_cliente) AS num_clientes
FROM clientes
GROUP BY YEAR(fecha_registro), MONTH(fecha_registro)
ORDER BY YEAR(fecha_registro) ASC, MONTH(fecha_registro) ASC;

/* En una consulta de GROUP BY, lo que hay en el SELECT tiene que estar agrupado(es decir, en el GROUP BY)
o AGREGADO (COUNT,AVG,MIN,MAX...) */

## 5) Fecha de primer y último cliente registrado
SELECT MIN(fecha_registro) AS primer_registro, MAX(fecha_registro) AS ultimo_registro
FROM clientes;

## 6) Número de países distintos con clientes
SELECT COUNT(DISTINCT pais) AS num_paises_con_clientes
FROM clientes;
/* DISTINCT puede entrar dentro del COUNT */
-- SELECT pais,COUNT(pais) FROM clientes GROUP BY pais;
SELECT COUNT(*) FROM (SELECT pais FROM clientes GROUP BY pais) AS tabla_nueva;
## 7) Conteo de clientes con email y sin email
SELECT REPLACE(RIGHT(email,3), 'com', 'si') AS tiene_email, COUNT(email) FROM clientes GROUP BY REPLACE(RIGHT(email,3), 'com', 'si');

## 8) Distribución de clientes por primera letra del nombre
SELECT LEFT(nombre, 1) AS letra_inicial, COUNT(*) AS personas
FROM clientes
GROUP BY LEFT(nombre, 1)
ORDER BY LEFT(nombre, 1);

# PRODUCTOS
## 9) Número total de productos
SELECT COUNT(*) AS num_productos FROM productos;

## 10) Número de productos por categoría
SELECT categoria, COUNT(*) AS num_productos 
FROM productos
GROUP BY categoria
ORDER BY categoria ASC;

## 11) Precio promedio de productos
SELECT ROUND(AVG(precio),2) AS precio_promedio FROM productos;

## 12) Precio mínimo y máximo de productos
SELECT MIN(precio), MAX(precio) FROM productos;

## 13) Stock total de productos
SELECT SUM(stock) AS stock_total FROM productos;

## 14) Stock total por categoría
SELECT categoria, SUM(stock) AS stock_total FROM productos GROUP BY categoria ORDER BY categoria ASC;

## 15) Valor de inventario total (stock * precio)
SELECT SUM(precio*stock) AS valor_inventario_total
FROM productos;

## 16) Valor de inventario por categoría
SELECT categoria, SUM(stock*precio) AS valor_inventario_total
FROM productos
GROUP BY categoria;

# PEDIDOS
## 18) Número total de pedidos
SELECT COUNT(*) AS numero_pedidos FROM pedidos;

## 19) Número de pedidos por estado
SELECT estado,COUNT(*) AS numero_pedidos FROM pedidos GROUP BY estado;

## 20) Total facturado (suma de la columna total)
SELECT SUM(coste_total) AS total_facturado FROM pedidos;

## 21) Promedio del total de pedidos
SELECT ROUND(AVG(coste_total),2) AS promedio_total FROM pedidos;

## 22) Pedido de mayor y menor importe
SELECT MIN(coste_total) AS mas_barato, MAX(coste_total) AS mas_caro FROM pedidos;

## 23) Número de pedidos por año
SELECT YEAR(fecha_pedido) AS año, COUNT(fecha_pedido) FROM pedidos GROUP BY YEAR(fecha_pedido) ORDER BY YEAR(fecha_pedido) ASC;

## 24) Total facturado por año
SELECT * from pedidos;
SELECT YEAR(fecha_pedido) AS año, SUM(coste_total) AS total_facturado FROM pedidos GROUP BY YEAR(fecha_pedido) ORDER BY YEAR(fecha_pedido) ASC;

## 25) Número de pedidos por mes de todos los años
SELECT YEAR(fecha_pedido) AS año, MONTH(fecha_pedido) AS mes, COUNT(id_pedido) FROM pedidos GROUP BY YEAR(fecha_pedido), MONTH(fecha_pedido) ORDER BY YEAR(fecha_pedido), MONTH(fecha_pedido) ASC;

## 26) Total facturado por estado
SELECT estado, SUM(coste_total) AS total_facturado FROM pedidos GROUP BY estado ORDER BY estado DESC;

## 27) Promedio del total por estado
SELECT estado, ROUND(AVG(coste_total),2) AS promedio_total FROM pedidos GROUP BY estado ORDER BY estado DESC;

# DETALLE_PEDIDO
## 29) Número de líneas de detalle registradas
SELECT * FROM detalle_pedido;

## 30) Total de unidades vendidas (suma de cantidad)
SELECT COUNT(cantidad) AS unidades_vendidas FROM detalle_pedido;

## 31) Precio promedio de las líneas de detalle
SELECT * FROM detalle_pedido;
SELECT ROUND(AVG(precio_unitario), 2) FROM detalle_pedido;

## 32) Cantidad promedio por línea
SELECT AVG(cantidad) FROM detalle_pedido

## 33) Número de líneas por producto
## 34) Unidades totales por producto
## 35) Ingreso total por producto (cantidad * precio_unitario)

# Otros ejemplos

## 1) ¿Cuántos clientes se han registrado por año y mes?
## 2) ¿Cuántos clientes españoles se han registrado por año y mes?
## 3) Ordenas las consultas anteriores
## 4) Precio promedio agrupando por categoría e inicial del nombre con más de 3 unidades de stock
## 5) ¿Cuántos clientes cuyo nombre empieza por 'A' se han registrado cada año?
## 6) ¿Cuántos productos se han pedido en cada pedido?
## 7) Obtén el listado de los pedidos que han solicitado más de 10 productos

