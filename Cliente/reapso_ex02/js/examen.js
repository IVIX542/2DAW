let salida = document.getElementById("salida-ejercicios");

/* Bloque 1 */
function ejercicioString() {
  let frase = prompt("Introduce una frase:");

  console.log(`La frase tiene ${frase.length} caracteres.`);

  console.log(`Frase en mayúsculas: ${frase.toUpperCase()}`);

  let palabras = frase.split(" ");

  let lista = document.createElement("ul");

  salida.appendChild(lista);

  for (let palabra of palabras) {
    let hijo = document.createElement("li");
    hijo.innerText = palabra;

    lista.appendChild(hijo);
  }
}

function ejercicioNumber() {
  let numString = "123.456";
  let numero = parseFloat(numString);

  salida.innerText = `Número con un decimal: ${numero.toFixed(1)}`;

  let aHex = 255;
  salida.innerText += `\n${aHex} en HEX: ${aHex.toString(16)}`;
}

function ejercicioMath() {
  let aleatorio = Math.floor(Math.random() * 10 + 1);
  salida.innerText = `Número aleatorio entre 1 y 10: ${aleatorio}`;

  let numero = 81;
  let rCuadrada = Math.sqrt(numero);
  salida.innerText += `\nLa raíz cuadrada de ${numero} es: ${rCuadrada}`;

  let radio = 5;
  let area = Math.PI * radio ** 2;
  salida.innerText += `\nEl área de un círculo con r=${radio} es: ${area.toFixed(3)}`;
}

function ejercicioDate() {
  let fecha = new Date();
  let fechaFormateada = `${fecha.getDate()}/${fecha.getMonth() + 1}/${fecha.getFullYear()}`;

  salida.innerText = `Fecha actual con formato: ${fechaFormateada}`;

  let numeroDia = new Date(2000, 0, 1).getDay(); // mantener zona horaria

  salida.innerText += `\nDía de la semana del 1/enero/2000: ${numeroDia}`;
}

// Funciones BOM
function mostrarSaludo() {
  let nombre = prompt("Introduce tu nombre: ");

  let titulo = document.createElement("h1");
  titulo.innerText = `Bienvenido ${nombre}!`;

  salida.appendChild(titulo);
}

function cambiarColor() {
  const colores = [
    "red",
    "blue",
    "green",
    "yellow",
    "orange",
    "purple",
    "pink",
    "black",
    "white",
    "gray",
  ];

  let color = colores[Math.floor(Math.random() * colores.length)]; // índice de 0 a x, no de 1 a x

  document.body.style.backgroundColor = color;
}

function infoNavegador() {
  let ancho = window.innerWidth;
  let alto = window.innerHeight;
  let estado = navigator.onLine;

  const URL = location.href;

  let pAncho = document.createElement("p");
  pAncho.innerText = `Ancho de la pantalla: ${ancho}px`;

  let pAlto = document.createElement("p");
  pAlto.innerText = `Alto de la pantalla: ${alto}px`;

  let pEstado = document.createElement("p");
  pEstado.innerText = estado ? "Estado: Online" : "Estado OffLine";

  let pUrl = document.createElement("p");
  pUrl.innerText = `URL: ${URL}`; // Mejor innerText que innerHTML

  salida.appendChild(pAlto);
  salida.appendChild(pAncho);
  salida.appendChild(pEstado);
  salida.appendChild(pUrl);
}

function volverAtras() {
  history.back();
}

/* Bloque 2 */
const r1 = document.getElementById("titulo-principal");
const r2 = document.getElementsByClassName("tarjeta disponible"); // no usar operador lógico
const r3 = document.getElementsByClassName("enlace-menu")[1];
const r4 = document.getElementById("catalogo").getElementsByClassName("texto");
const r5 = document
  .getElementById("pasos-reserva")
  .getElementsByTagName("li")[2]; // faltaba el índice
const r6 = document.querySelector("#libro-js>h3");
const r7 = document.querySelector("a[href^='https://']");
const r8 = document.querySelector("#catalogo>p:nth-of-type(2)");
const r9 = document.querySelectorAll("a[href$='.pdf']"); // faltaba el corchete final
const r10 = document.querySelectorAll(".reservar:not([disabled])");

/* Bloque 3 */
const btnCrear = document.getElementById("crear");
btnCrear.removeAttribute("disabled");

const contenedor = document.getElementById("contenedor");

let tabla = document.createElement("table");
let cabecera = document.createElement("thead");

let numElemento = 0;

btnCrear.addEventListener("click", creaSiguiente);

function creaSiguiente() {
  numElemento++;

  console.log(`Iteración nº: ${numElemento}`);

  switch (numElemento) {
    case 1:
      tabla.setAttribute("id", "mi_tabla");

      contenedor.appendChild(tabla);

      crearPaso("Crear tabla");
      // break;
    case 2:
      tabla.appendChild(cabecera);

      crearPaso("Añadir cabecera");
      // break;
    case 3:
      let fila = document.createElement("tr");
      for (let i = 0; i < 3; i++) {
        let celda = document.createElement("td");
        celda.innerText = `Cabecera ${i + 1}`;
        celda.scope = "col";

        fila.appendChild(celda);
      }
      cabecera.appendChild(fila);

      crearPaso("Crear fila con celdas");
      // break;
    case 4:
      let cuerpo = document.createElement("tbody");
      
      tabla.appendChild(cuerpo);

      crearPaso("Crear el cuerpo de la tabla");
      // break;
    case 5:
      let cuerpo2 = document.querySelector("tbody");
      
      for (let i = 0; i < 7; i++) {
        let fila = document.createElement("tr");
        cuerpo2.appendChild(fila);
      }

      crearPaso("Añadir filas al cuerpo de la tabla")
      // break;
    case 6:
      let filas = document.querySelectorAll("tbody tr");
      let i = 1; //NOTE: declarar el índice fuera del bucle

      for (let fila of filas) {
        for (let j = 1; j < 4; j++) {
          let celda = document.createElement("td");
          celda.innerText = `${i} :: ${j}`

          console.log(i + " " + j);
          fila.appendChild(celda);
        }
        i++;
      }
      
      break;
    default:
      btnCrear.setAttribute("disabled", "true");
  }
}

function crearPaso(mensaje) {
  const mensajes = document.getElementById("mensajes");

  let paso = document.createElement("li");
  paso.innerText = mensaje;

  mensajes.appendChild(paso);
}
