# 2DAW · Desarrollo de Aplicaciones Web

Repositorio de mi formación en **2.º de Desarrollo de Aplicaciones Web (2DAW)**. Aquí organizo apuntes, ejercicios, prácticas, proyectos y entregas del curso.

## Contenido

- [Tecnologías y herramientas](#tecnologías-y-herramientas)
- [Herramientas útiles](#herramientas-útiles)
- [Convención de commits](#convención-de-commits)
  - [Formato](#formato)
  - [Asignaturas](#asignaturas)
  - [Tipos de commit](#tipos-de-commit)
  - [Ámbitos y archivos](#ámbitos-y-archivos)
  - [Recomendaciones](#recomendaciones)
  - [Comandos para consultar el historial](#comandos-para-consultar-el-historial)
- [Autor](#autor)

## Tecnologías y herramientas

| Área | Tecnologías y herramientas |
| --- | --- |
| Frontend | HTML5, CSS3 y JavaScript (ES6+) |
| Backend | Node.js y Express.js |
| Control de versiones | Git y GitHub |
| Entorno de desarrollo | Visual Studio Code |

## Herramientas útiles

El círculo verde indica que el repositorio de GitHub se ha encontrado accesible al comprobar el enlace. El estado no indica si el proyecto sigue activo o mantenido.

### Herramienta general

- [HTML Preview](https://htmlpreview.github.io/): permite previsualizar un archivo HTML alojado en otro repositorio de GitHub sin configurar GitHub Pages.

### Cliente

- 🟢 [mdn/learning-area](https://github.com/mdn/learning-area): ejemplos y ejercicios de HTML, CSS y JavaScript.
- 🟢 [wesbos/JavaScript30](https://github.com/wesbos/JavaScript30): 30 prácticas de JavaScript vanilla sobre DOM, eventos, arrays y almacenamiento local.

### Despliegue

- 🟢 [apache/httpd](https://github.com/apache/httpd): código fuente y documentación del servidor Apache.
- 🟢 [actions/starter-workflows](https://github.com/actions/starter-workflows): plantillas de GitHub Actions para automatización, publicación y despliegue.

### Express

- 🟢 [expressjs/express](https://github.com/expressjs/express): repositorio oficial de Express, con ejemplos del framework usado en las prácticas.
- 🟢 [typicode/json-server](https://github.com/typicode/json-server): crea una API REST de prueba a partir de un archivo JSON.

### Interfaces

- 🟢 [w3c/aria-practices](https://github.com/w3c/aria-practices): ejemplos de componentes web accesibles, como menús, pestañas y cuadros de diálogo.
- 🟢 [animate-css/animate.css](https://github.com/animate-css/animate.css): biblioteca de animaciones CSS para consultar como referencia en las prácticas visuales.

### Python

- 🟢 [realpython/python-basics-exercises](https://github.com/realpython/python-basics-exercises): ejercicios prácticos de fundamentos de Python.
- 🟢 [TheAlgorithms/Python](https://github.com/TheAlgorithms/Python): implementaciones educativas de algoritmos, búsquedas, ordenación y estructuras de datos.

### React

- 🟢 [reactjs/react.dev](https://github.com/reactjs/react.dev): código y documentación oficial de React, con ejemplos de componentes e interactividad.
- 🟢 [vitest-dev/vitest](https://github.com/vitest-dev/vitest): framework de pruebas que se integra con Vite para probar funciones y componentes.

### Servidor

- 🟢 [spring-guides/gs-serving-web-content](https://github.com/spring-guides/gs-serving-web-content): ejemplo de Spring MVC que utiliza Thymeleaf para generar páginas.
- 🟢 [spring-projects/spring-petclinic](https://github.com/spring-projects/spring-petclinic): aplicación de ejemplo más completa con Spring Boot, Thymeleaf y persistencia de datos.

### Inglés

- [British Council LearnEnglish: Present simple](https://learnenglish.britishcouncil.org/free-resources/grammar/a1-a2/present-simple): explicación y ejercicios interactivos de nivel A1–A2 relacionados con los apuntes del módulo.
- [Cambridge English: Present simple and continuous questions](https://www.cambridgeenglish.org/learning-english/activities-for-learners/a1g002-present-simple-and-present-continuous-questions): práctica para formar preguntas y distinguir ambos tiempos.

### Sostenibilidad

- [Sustainable Web Design Guidelines](https://sustainablewebdesign.org/guidelines/): recomendaciones para diseñar, desarrollar y alojar servicios web de forma más sostenible.
- [Green Web Foundation Tools](https://www.thegreenwebfoundation.org/tools/): herramientas para comprobar si una web usa alojamiento verificado como sostenible y explorar alternativas.
## Convención de commits

Uso un estándar basado en **Conventional Commits**, adaptado para indicar la asignatura, el tipo de cambio y el proyecto o archivo afectado.

### Formato

```text
[ASIGNATURA] tipo(ámbito): descripción breve en infinitivo
```

Por ejemplo:

```text
[SE] feat(gestion_alumnos): traducir las plantillas al español
```

Si el commit corresponde a apuntes o ejercicios generales, se omite el ámbito:

```text
[DI] docs: añadir apuntes de teoría 2.2 y 3.1
```

Para un cambio en un archivo de la raíz que afecta a todo el curso, se omite el prefijo de asignatura:

```text
docs(README.md): actualizar la guía de commits
```

### Asignaturas

| Prefijo | Carpeta | Módulo |
| --- | --- | --- |
| `[CL]` | `Cliente` | Desarrollo Web en Entorno Cliente |
| `[DI]` | `Despliegue` | Despliegue de Aplicaciones Web |
| `[EX]` | `Express_js` | Backend con Node.js y Express |
| `[IN]` | `Interfaces` | Diseño de Interfaces Web |
| `[PY]` | `Python` | Programación en Python |
| `[RE]` | `React` | Desarrollo Frontend con React |
| `[SE]` | `Servidor` | Desarrollo Web en Entorno Servidor |

### Tipos de commit

| Tipo | Cuándo usarlo | Ejemplo |
| --- | --- | --- |
| `feat` | Añadir una funcionalidad, ejercicio o práctica | `[SE] feat(gestion_alumnos): traducir las plantillas al español` |
| `fix` | Corregir un error o fallo en el código | `[CL] fix(selectores): corregir la validación del apartado C` |
| `style` | Cambiar el aspecto o formato sin alterar la lógica | `[IN] style(portfolio): ajustar los puntos de ruptura del menú móvil` |
| `refactor` | Reorganizar código sin cambiar su comportamiento | `[EX] refactor(routing): separar los controladores de req.query` |
| `docs` | Añadir o actualizar apuntes, comentarios o documentación | `[DI] docs: añadir apuntes de teoría 2.2 y 3.1` |
| `chore` | Cambiar configuración, estructura o tareas de mantenimiento | `[RE] chore(my-react-project): configurar la estructura inicial` |

### Ámbitos y archivos

No incluyo rutas completas: Git ya registra qué archivos han cambiado. El ámbito entre paréntesis depende del cambio.

- **Cambio dentro de un proyecto:** uso el nombre del proyecto en minúsculas, con `snake_case` o `kebab-case`, y menciono el archivo en la descripción.

  ```text
  [SE] fix(gestion_alumnos): corregir la validación del DNI en alumnos.php
  [RE] feat(my-react-project): añadir el estado del contador en App.jsx
  ```

  Si hay archivos con el mismo nombre, añado a la descripción la carpeta inmediata, por ejemplo: `corregir los enlaces en admin/index.html`.

- **Archivo suelto o de configuración:** uso el nombre y la extensión del archivo como ámbito.

  ```text
  [EX] feat(server.js): añadir un ejemplo de parámetros con req.query
  [CL] feat(selectores.html): completar los ejercicios del apartado C
  ```

### Recomendaciones

1. En GitHub Desktop, escribe la línea completa del commit en **Summary (required)**. Deja **Description** vacío, salvo que necesites explicar un cambio complejo.
2. Escribe la descripción con un verbo en infinitivo, como *añadir*, *corregir*, *traducir* o *completar*. Evita repetir la acción que ya indica el tipo: usa `feat(gestion_alumnos): añadir perfiles`, por ejemplo.
3. Empieza la descripción en minúscula y no añadas un punto final.
4. Procura que la línea principal tenga menos de 72 caracteres para que se muestre completa en GitHub.
5. Agrupa en cada commit una sola tarea lógica y, cuando corresponda, los cambios de una misma asignatura o carpeta.

### Comandos para consultar el historial

```bash
# Ver los commits de una asignatura
 git log --oneline --grep="\[SE\]"

# Ver los commits que corrigen errores
 git log --oneline --grep="fix("

# Ver los commits de un proyecto
 git log --oneline --grep="(gestion_alumnos)"
```

## Autor

**Iván López Benítez** · Alumno de 2DAW



