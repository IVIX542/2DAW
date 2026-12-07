# Examen Práctico de Programación en Python - 1ª Evaluación
**Módulo:** Desarrollo de Aplicaciones Web (DAW)  
**Objetivo:** Simulación de examen para afianzar conceptos de tipos de datos, strings, listas, tuplas, diccionarios y flujo de control.

---

## Ejercicio 1: Gestión de Empleados y Strings (2.5 Puntos)
Escribe un programa en Python que realice las siguientes operaciones con cadenas de texto:

1. Declara una variable con el siguiente texto bruto (incluyendo espacios extra):
   `" id: emp-4521 , NOMBRE: marta gómez , DEPARTAMENTO: desarrollo software "`
2. Realiza las siguientes transformaciones:
   - Limpia los espacios sobrantes al principio y al final.
   - Extrae el ID, el nombre y el departamento utilizando los métodos de búsqueda de subcadenas (`find`, `index` o slicing).
   - Formatea el nombre en formato título (`title()`) y cambia los guiones del ID por guiones bajos (`_`).
   - Comprueba si el texto contiene la palabra `"desarrollo"`.
3. Muestra un informe formateado por pantalla con el siguiente aspecto:
   ```text
   === FICHA DE EMPLEADO ===
   ID Normalizado: emp_4521
   Nombre: Marta Gómez
   Departamento: Desarrollo Software
   Contiene 'desarrollo': True
   -------------------------
   ```

---

## Ejercicio 2: Operaciones Avanzadas con Tuplas (2.0 Puntos)
Dada la siguiente tupla que almacena las ventas diarias (en euros) de una semana de una tienda:
`ventas_semana = (1250.50, 890.00, 1430.25, 990.00, 2100.00, 2450.75, 650.00)`

Escribe un script que calcule y muestre:
1. El número total de días registrados.
2. La venta del primer y último día de la semana.
3. La venta máxima, la venta mínima y en qué posiciones (índices) ocurrieron.
4. El total acumulado de ventas de la semana y la media diaria.
5. Convierte la tupla a lista, añade un nuevo día con ventas de `1800.00`, y vuelve a convertirla en tupla mostrando el resultado final.

---

## Ejercicio 3: Control de Flujo y Listas (2.5 Puntos)
Crea un script que gestione una lista de números enteros:
`numeros = [12, 45, -3, 88, 33, -10, 60, 22]`

Utiliza un bucle `for` junto con el control de flujo adecuado para recorrer la lista aplicando las siguientes reglas:
1. If encuentras un número negativo, imprime `"Número negativo detectado, saltando..."` y usa `continue` para pasar al siguiente.
2. If encuentras un número mayor que `75`, imprime `"¡Límite superado!"` y detén la ejecución del bucle por completo usando `break`.
3. Para cualquier otro número válido, calcula y muestra por pantalla el resultado de multiplicarlo por `3`.

---

## Ejercicio 4: Diccionarios y Estructuras Complejas (3.0 Puntos)
Crea un programa que simule un pequeño sistema de inventario de una tienda de informática utilizando diccionarios anidados:

1. Define un diccionario llamado `inventario` que contenga al menos 3 productos. Cada clave será el nombre del producto, y su valor otro diccionario con las claves: `"precio"`, `"stock"` y `"categorias"` (esta última una lista con etiquetas).
   *Ejemplo de estructura:*
   ```python
   inventario = {
       "Portátil": {"precio": 799.99, "stock": 5, "categorias": ["Informática", "Oferta"]},
       # ... añade dos más ...
   }
   ```
2. Pide al usuario por teclado el nombre de un producto a consultar:
   - Si el producto existe en el diccionario, muestra su precio, stock y sus categorías.
   - Si no existe, muestra un mensaje indicando que el producto no se encuentra en el inventario.
3. Recorre todo el diccionario con un bucle `for` (`.items()`) para calcular y mostrar el **valor total del inventario** de cada producto individual (`precio * stock`) y al final el valor global de toda la tienda.

---

## 📌 CHULETA RÁPIDA DE PYTHON (Para el Examen)

### 1. Manipulación de Cadenas (Strings)
- **Limpiar espacios:** `texto.strip()` (elimina espacios al inicio y final).
- **Mayúsculas/Minúsculas:** `texto.upper()`, `texto.lower()`, `texto.capitalize()`, `texto.title()`.
- **Reemplazar:** `texto.replace("viejo", "nuevo")`.
- **Buscar subcadena:** `texto.find("sub")` (devuelve el índice o `-1` si no está), `"sub" in texto` (devuelve `True`/`False`).
- **Longitud:** `len(texto)`.
- **Slicing:** `texto[inicio:fin]` (el índice `fin` no se incluye).
- **Comprobaciones:** `texto.startswith("pre")`, `texto.endswith(".pdf")`.
- **Dividir cadena en lista:** `texto.split(", ")`.

### 2. Tuplas `()`
- Son **inmutables** (no se pueden modificar, añadir ni eliminar elementos directamente).
- **Conversión a lista para modificar:** `mi_lista = list(mi_tupla)`, luego modificas y reconviertes: `mi_tupla = tuple(mi_lista)`.
- **Operaciones útiles:** `len(tupla)`, `max(tupla)`, `min(tupla)`, `sum(tupla)`, `tupla.count(elem)`, `tupla.index(elem)`.

### 3. Listas `[]`
- Son **mutables**.
- **Añadir elementos:** `lista.append(elem)` (al final), `lista.insert(indice, elem)` (en posición concreta).
- **Eliminar elementos:** `lista.remove(elem)` (elimina por valor), `lista.pop(indice)` (elimina y devuelve por índice, por defecto el último), `del lista[indice]`.
- **Unir listas:** `lista1.extend(lista2)`.
- **Ordenar / Invertir:** `lista.sort()`, `lista.reverse()`.

### 4. Diccionarios `{}`
- **Estructura:** `diccionario = {"clave": valor, ...}`
- **Acceso y modificación:** `diccionario["clave"] = nuevo_valor`
- **Añadir nuevo:** `diccionario["nueva_clave"] = valor`
- **Eliminar:** `valor_eliminado = diccionario.pop("clave")`
- **Obtener claves / valores / items:** `diccionario.keys()`, `diccionario.values()`, `diccionario.items()`
- **Recorrido con `for`:**
  ```python
  for clave, valor in diccionario.items():
      print(clave, valor)
  ```

### 5. Control de Flujo y Bucles
- **Condicionales:**
  ```python
  if condicion1:
      pass
  elif condicion2:
      pass
  else:
      pass
  ```
- **Bucle `for` (recorrer elementos o rangos):**
  ```python
  for elemento in coleccion:
      pass
      
  for i in range(inicio, fin, salto): # ej: range(0, len(lista))
      pass
  ```
- **Bucle `while`:**
  ```python
  while condicion:
      # actualizar variable de control para evitar bucle infinito
  ```
- **Sentencias de control en bucles:**
  - `break`: Rompe y sale del bucle por completo.
  - `continue`: Salta a la siguiente iteración del bucle actual.
