# Examen Práctico Global: Gestor de Biblioteca y Aula

**Instrucciones generales:**
* **Duración:** 90 minutos. **Puntuación total:** 10 puntos.
* Crea una carpeta de proyecto con `index.html` y la subcarpeta `js/examen.js` (vinculado mediante el atributo `defer`).
* **No modifiques** el HTML base; toda la lógica, consultas y estilos deben programarse exclusivamente en `js/examen.js`.
* Para evitar que `innerHTML +=` elimine los eventos asignados con `addEventListener` en otros botones, las salidas del Bloque 1 se insertarán dentro de `<div id="salida-ejercicios"></div>` mediante `salida.innerHTML += ...`.

---

## Archivo base (`index.html`)

```html
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Examen Global JS - Biblioteca del Aula</title>
  <script src="js/examen.js" defer></script>
</head>
<body>
  <header id="cabecera">
    <h1 id="titulo-principal">Biblioteca del Aula</h1>
    <p id="lema" class="texto secundario">Aprender, practicar y compartir.</p>
    <nav id="menu-principal" aria-label="Menú principal">
      <ul id="lista-menu">
        <li><a id="enlace-inicio" class="enlace-menu activo" href="#catalogo">Inicio</a></li>
        <li><a class="enlace-menu" href="#recursos">Recursos</a></li>
        <li><a class="enlace-menu" href="#contacto">Contacto</a></li>
        <li><a class="enlace-menu" href="#tabla-zona">Inventario</a></li>
      </ul>
    </nav>
  </header>

  <section id="panel-nativos">
    <h2>Bloque 1: Objetos Nativos y BOM</h2>
    <button onclick="location.reload()">Recargar Página</button>
    <button onclick="ejercicioString()">1. String</button>
    <button onclick="ejercicioNumber()">2. Number</button>
    <button onclick="ejercicioMath()">3. Math</button>
    <button onclick="ejercicioDate()">4. Date</button>
    <button onclick="mostrarSaludo()">5. Saludo</button>
    <button onclick="cambiarColor()">6. Cambiar Fondo</button>
    <button onclick="infoNavegador()">7. Info BOM</button>
    <button onclick="volverAtras()">8. Volver Atrás</button>
    <div id="salida-ejercicios"></div>
  </section>

  <hr>

  <main id="contenido">
    <section id="catalogo" class="seccion">
      <h2>Catálogo de libros</h2>
      <p id="saludo" class="texto">Consulta los títulos disponibles.</p>
      <p class="texto destacado">Novedades semanales en el aula.</p>
      <div id="aviso" class="caja">
        <p class="texto aviso">Recuerda devolver los libros a tiempo.</p>
      </div>

      <div id="lista-libros" class="rejilla">
        <article id="libro-html" class="tarjeta disponible" data-categoria="web">
          <h3>HTML desde cero</h3>
          <p class="autor">Ana López</p>
          <button type="button" class="boton reservar" data-libro="html">Reservar HTML</button>
        </article>

        <article id="libro-css" class="tarjeta prestado" data-categoria="web">
          <h3>CSS paso a paso</h3>
          <p class="autor">Luis Martín</p>
          <button type="button" class="boton reservar" data-libro="css" disabled>Reservar CSS</button>
        </article>

        <article id="libro-js" class="tarjeta disponible destacado" data-categoria="web">
          <h3>JavaScript y el DOM</h3>
          <p class="autor">Marta Ruiz</p>
          <button type="button" class="boton reservar" data-libro="js">Reservar JS</button>
        </article>

        <article id="libro-python" class="tarjeta disponible" data-categoria="sistemas">
          <h3>Python para sistemas</h3>
          <p class="autor">Diego Pérez</p>
          <button type="button" class="boton reservar" data-libro="python">Reservar Python</button>
        </article>
      </div>
    </section>

    <section id="recursos" class="seccion">
      <h2>Recursos de consulta</h2>
      <ul id="lista-recursos">
        <li class="recurso"><a href="https://developer.mozilla.org/es/" target="_blank">MDN</a></li>
        <li class="recurso"><a href="https://www.w3.org/" target="_blank">W3C</a></li>
        <li class="recurso"><a href="documentos/guia-html.pdf" download>Guía HTML</a></li>
        <li class="recurso"><a href="documentos/guia-css.pdf" download>Guía CSS</a></li>
      </ul>
      <ol id="pasos-reserva">
        <li>Busca un libro.</li>
        <li>Comprueba su disponibilidad.</li>
        <li>Solicita la reserva.</li>
      </ol>
    </section>

    <section id="contacto" class="seccion">
      <h2>Solicita información</h2>
      <form id="form-contacto">
        <input id="nombre" class="entrada" type="text" name="nombre" placeholder="Tu nombre" required>
        <input id="correo" class="entrada" type="email" name="correo" placeholder="Tu correo" required>
        <button id="enviar" class="boton" type="submit">Enviar</button>
        <button id="limpiar" class="boton secundario" type="reset">Limpiar</button>
      </form>
    </section>

    <hr>

    <section id="tabla-zona">
      <h2>Bloques 3 y 4: Tabla paso a paso y Tailwind</h2>
      <button id="crear" type="button">Crear</button>
      <div id="divMensajes">
        <h3>Pasos realizados</h3>
        <ol id="mensajes"></ol>
      </div>
      <div id="contenedor"></div>
    </section>
  </main>
</body>
</html>
```

---

## Bloque 1: Objetos Nativos y del Navegador — BOM (2,5 puntos)

Implementa las funciones llamadas por los botones de `#panel-nativos`, añadiendo el resultado HTML dentro de `document.getElementById("salida-ejercicios")`:

1. **`ejercicioString()` (0,5 pts):** Pide una frase con `prompt()`, muestra cuántos caracteres tiene (`.length`), muéstrala en mayúsculas (`.toUpperCase()`) y divídela por espacios (`.split(" ")`) para imprimir cada palabra dentro de una lista `<ul>`.
2. **`ejercicioNumber()` (0,25 pts):** Convierte `"123.456"` con `parseFloat()`, muéstralo con 1 decimal mediante `.toFixed(1)` y convierte el número `255` a hexadecimal con `.toString(16)`.
3. **`ejercicioMath()` (0,5 pts):** Genera un número entero aleatorio entre `1` y `10` (`Math.floor` y `Math.random`), calcula la raíz cuadrada de `81` (`Math.sqrt`) y calcula el área de un círculo de radio `5` usando `Math.PI`.
4. **`ejercicioDate()` (0,5 pts):** Crea un objeto `new Date()`, muestra la fecha actual en formato `dd/mm/yyyy` (`.getDate()`, `.getMonth() + 1`, `.getFullYear()`) y muestra el número o nombre del día de la semana que cayó el **1 de enero de 2000** usando `.getDay()`.
5. **Funciones BOM (0,75 pts):**
   * `mostrarSaludo()`: pide el nombre con `prompt()` y añade un `<h1>` con el saludo.
   * `cambiarColor()`: cambia `document.body.style.backgroundColor` eligiendo al azar un color de un array definido por ti.
   * `infoNavegador()`: muestra en párrafos el ancho y alto de la ventana (`window.innerWidth`, `window.innerHeight`), la URL actual (`location.href`) y el estado de conexión (`navigator.onLine`).
   * `volverAtras()`: retrocede una página en el historial mediante `history.back()`.

---

## Bloque 2: Selección de elementos del DOM (2,5 puntos)

Sin modificar ningún elemento ni estilo, guarda cada selección en las variables `r1` a `r10` (1 o 2 líneas por cuestión) usando **únicamente** los métodos y selectores indicados:

1. **`r1` (0,25 pts):** Selecciona el título `titulo-principal` con `getElementById`.
2. **`r2` (0,25 pts):** Selecciona todos los elementos que tengan simultáneamente las clases `tarjeta` y `disponible` con `getElementsByClassName`.
3. **`r3` (0,25 pts):** Selecciona el segundo enlace del menú (`enlace-menu`) usando `getElementsByClassName` y un índice.
4. **`r4` (0,25 pts):** Selecciona los elementos con clase `texto` dentro de `catalogo` combinando `getElementById` y `getElementsByClassName`.
5. **`r5` (0,25 pts):** Selecciona el tercer elemento `<li>` de `pasos-reserva` combinando `getElementById`, `getElementsByTagName` y un índice.
6. **`r6` (0,25 pts):** Selecciona el título `<h3>` dentro de `libro-js` con `querySelector`.
7. **`r7` (0,25 pts):** Selecciona el primer enlace cuyo `href` empiece por `https://` usando `querySelector` y `[href^="https://"]`.
8. **`r8` (0,25 pts):** Selecciona el segundo párrafo `<p>` hijo directo de `catalogo` usando `querySelector` y `:nth-of-type()`.
9. **`r9` (0,25 pts):** Selecciona todos los enlaces cuyo `href` termine en `.pdf` usando `querySelectorAll` y `[href$=".pdf"]`.
10. **`r10` (0,25 pts):** Selecciona todos los botones `.reservar` que **no** tengan el atributo `disabled` usando `querySelectorAll` y `:not()`.

---

## Bloque 3: Construcción incremental de la tabla y CSS clásico (2,5 puntos)

Vincula mediante `addEventListener("click", creaSiguiente)` el botón `#crear` para que, usando un contador `numElemento` y un `switch`, ejecute los siguientes pasos dejando constancia con `creaPaso(mensaje)` (añadiendo un `<li>` a `#mensajes`):

1. **Pulsación 1 (0,5 pts):** Crea `<table id="mitabla">` y añádela a `#contenedor` (`createElement`, `appendChild`).
2. **Pulsación 2 (0,25 pts):** Crea un `<thead>` y añádelo como hijo de la tabla.
3. **Pulsación 3 (0,5 pts):** Crea un `<tr>` y, con un bucle `for`, añade **3 celdas** `<th>` con `scope="col"` y texto `"Cabecera 1"`, `"Cabecera 2"`, `"Cabecera 3"` dentro del `<thead>`.
4. **Pulsación 4 (0,25 pts):** Crea un `<tbody>` y añádelo a la tabla.
5. **Pulsación 5 (0,25 pts):** Localiza el `<tbody>` con `querySelector("tbody")` y añade **7 filas** `<tr>` vacías.
6. **Pulsación 6 (0,5 pts):** Selecciona `tbody tr` con `querySelectorAll` y recorre cada fila con `forEach` para añadir **3 celdas** `<td>` con el texto `"Fila X, columna Y"`.
7. **Pulsaciones 7 y 8 (0,25 pts):** En la pulsación 7, crea un `<style>` con la regla `.tabla_borde { border: 2px solid #334155; }`, añádelo a `document.head` y aplica la clase a la tabla con `classList.add("tabla_borde")`. En la pulsación 8, retira la clase con `classList.remove("tabla_borde")`.

---

## Bloque 4: Carga dinámica de Tailwind CSS v4 y diseño adaptable (2,5 puntos)

Continúa el `switch` del botón `#crear` desde la pulsación 9 hasta la 13:

1. **Pulsación 9 — Carga asíncrona (0,75 pts):** Crea un elemento `<script>` con `src = "https://cdn.jsdelivr.net/npm/@tailwindcss/browser@4"`, desactiva `#crear` durante la descarga y añádelo a `document.head`. En el evento `load`, añade `"list-decimal"` y `"list-inside"` a `#mensajes`, registra el paso y reactiva el botón. En el evento `error`, elimina el script, resta `1` a `numElemento`, reactiva el botón y muestra un `alert()`.
2. **Pulsación 10 — Rejilla adaptable (0,5 pts):** Crea un `<div>` con clases `"grid"`, `"grid-cols-1"`, `"md:grid-cols-2"`, `"gap-6"`, insértalo antes de `#divMensajes` con `.before()` y mueve dentro de él `#divMensajes` y `#contenedor` usando `.appendChild()`.
3. **Pulsación 11 — Estilos generales (0,5 pts):** Aplica con `classList.add()` las clases `"mx-auto"`, `"max-w-5xl"`, `"p-6"` a `document.body`; `"mb-4"`, `"text-3xl"`, `"font-bold"` al `<h1>` principal; y `"mb-6"`, `"rounded-lg"`, `"bg-indigo-700"`, `"px-4"`, `"py-2"`, `"font-semibold"`, `"text-white"`, `"hover:bg-indigo-800"`, `"disabled:opacity-50"` al botón `#crear`.
4. **Pulsación 12 — Estilos de tabla (0,5 pts):** Añade `"overflow-x-auto"` a `#contenedor`; `"w-full"`, `"border-collapse"`, `"text-sm"` a la tabla; `"bg-indigo-100"` al `<thead>`; `"border"`, `"border-slate-300"`, `"p-2"`, `"text-left"` a todos los `th, td` (`querySelectorAll`); y `"even:bg-slate-50"` a cada `tbody tr`.
5. **Pulsación 13 — Resaltado final (0,25 pts):** Aplica `"mb-2"`, `"text-xl"`, `"font-semibold"` al `<h3>` de `#divMensajes`, añade `"space-y-1"`, `"[&>li:last-child]:font-semibold"`, `"[&>li:last-child]:text-indigo-700"` a `#mensajes`, registra el último paso y desactiva definitivamente `#crear` (`disabled = true`).

---

## Comprobación final en consola

Tras probar los botones y completar las 13 pulsaciones de `#crear`, verifica en la consola del navegador:

```javascript
r2.length // Debe devolver 3
r10.length // Debe devolver 3
document.querySelectorAll("#mitabla tbody td").length // Debe devolver 21
document.querySelectorAll("#mensajes > li").length // Debe devolver 13
```