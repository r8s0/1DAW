# Consultas SQL Graduales para tiendaonline-data.sql
USE tienda_online;

## O. Intro

### Mostrar todas las tablas

show tables;

### Mostrar la estructura de la tabla clientes

EXPLAIN clientes;

## 1. Consultas Básicas

### 1.1. Mostrar todos los clientes registrados

SELECT * 
FROM clientes;

### 1.2. Mostrar todos los productos disponibles

SELECT * 
FROM productos;

### 1.3. Mostrar todos los pedidos realizados

SELECT * 
FROM pedidos;

## 2. Consultas Básicas seleccionando campos específicos

### 2.1. Mostrar solo el nombre y el email de todos los clientes

SELECT nombre,email 
FROM clientes;

### 2.2. Mostrar solo el nombre y el precio de todos los productos

SELECT nombre,precio 
FROM productos;

### 2.3. Mostrar solo el nombre y el estado de todos los pedidos

SELECT id_pedido,estado 
FROM pedidos;

## 3. Consultas con ORDER BY, SORT y LIMIT

### 3.1. Mostrar los productos ordenados por precio de mayor a menor

SELECT * 
FROM productos 
ORDER BY precio DESC;

### 3.2. Mostrar los pedidos ordenados por fecha de pedido de más reciente a más antigua

SELECT * 
FROM pedidos 
ORDER BY fecha_pedido DESC;

### 3.3. Mostrar los 5 primeros clientes registrados

SELECT * 
FROM clientes 
ORDER BY fecha_registro ASC LIMIT 5;

### 3.4. Mostrar los 3 últimos pedidos realizados

SELECT * 
FROM pedidos 
ORDER BY fecha_pedido DESC LIMIT 3;

## 4. Filtros avanzados (IN, BETWEEN, LIKE...)

### 4.1. Mostrar los productos cuyo precio esté entre 100 y 500 euros

SELECT * 
FROM productos 
WHERE precio BETWEEN 100 AND 500;

### 4.2. Mostrar los clientes que sean de España

SELECT * 
FROM clientes 
WHERE pais IN('España');

### 4.3. Mostrar los pedidos que tengan un estado que no sea 'pendiente'

SELECT * 
FROM pedidos 
WHERE estado = 'entregado' OR estado = 'enviado' OR estado = 'cancelado';

### 4.4. Mostrar los productos cuyo nombre contenga la palabra 'Laptop'

SELECT nombre 
FROM productos 
WHERE nombre LIKE '%Laptop%';

### 4.5. Buscar productos cuyo nombre comiencen por 'Laptop' o 'laptop'

SELECT nombre 
FROM productos 
WHERE nombre LIKE 'Laptop%' OR 'laptop%';

### 4.6. Mostrar los clientes que tengan un email que contenga '@example.com'

SELECT * 
FROM clientes 
WHERE email LIKE '%@example.com%';

### 4.7. Mostrar los productos cuya categoría sea 'Electrónica' o 'Muebles' usando el operador IN

SELECT * 
FROM productos 
WHERE categoria IN('Electrónica','Muebles');

### 4.8. Mostrar los pedidos que tengan un total entre 100 y 500 euros

SELECT * 
FROM pedidos 
WHERE coste_total BETWEEN 100 AND 500;

## 5. Ejemplos con funciones de cadenas, numéricas y de fechas

### Numéricas

#### 5.1. Obtener la longitud del nombre de cada cliente

SELECT nombre,CHAR_LENGTH(nombre) AS longitud_nombre
FROM clientes;

#### 5.2. Obtener el total de pedidos realizados

SELECT COUNT(*) AS total_pedidos
FROM pedidos;

#### 5.3. Obtener el precio promedio de los productos

SELECT ROUND(AVG(precio),2) AS media_precio
FROM productos;

#### 5.4. Obtener el precio más bajo de los productos

SELECT MIN(precio)
FROM productos;

#### 5.5. Obtener el precio más alto de los productos

SELECT MAX(precio)
FROM productos;

### Funciones de cadena

#### 5.6. Convertir el nombre de los productos a mayúsculas

SELECT UPPER(nombre) 
FROM productos;

#### 5.7. Convertir el nombre de los clientes a minúsculas

SELECT LOWER(nombre)
FROM clientes;

#### 5.8. Obtener los primeros 3 caracteres del nombre de cada producto

SELECT LEFT(nombre,3)
FROM productos;

#### 5.9. Obtener los últimos 3 caracteres del nombre de cada producto

SELECT RIGHT(nombre, 3) 
FROM productos;

### Funciones de fecha

#### 5.10. Obtener la fecha de hoy

SELECT CURRENT_DATE();

#### 5.11. Calcular cuántos días han pasado desde el registro de cada cliente hasta hoy

SELECT nombre, TIMESTAMPDIFF(DAY, (fecha_registro), CURRENT_DATE()) AS dias_pasados
FROM clientes;
