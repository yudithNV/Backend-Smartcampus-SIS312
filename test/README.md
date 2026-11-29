# Pruebas Unitarias con TDD - SmartCampus

Software elegido: **SmartCampus** (backend `smartcampus-backend-SIS312` + frontend `smartcampus-frontend-SIS312`).

Esta carpeta `test/` contiene las 75 pruebas unitarias desarrolladas con TDD (Entregable #5, Calidad de Software, Grupo C). Es un proyecto Maven independiente: no modifica ni depende del código de la aplicación.

Integrantes:

| Integrante | Carpeta | Módulo | Pruebas |
|---|---|---|---|
| MARQUEZ ANCASI ALAN IVAN | `MARQUEZ_ANCASI_ALAN_IVAN` | Usuarios | 15 |
| MENCHACA RIVERO LUIS ANDRES | `MENCHACA_RIVERO_LUIS_ANDRES` | Eventos | 15 |
| NOA VARGAS YUDITH | `NOA_VARGAS_YUDITH` | Quejas | 15 |
| SEVERICH ARAMAYO AXL KEVIN | `SEVERICH_ARAMAYO_AXL_KEVIN` | Noticias | 15 |
| TORREZ CALLE ALVARO ARIEL | `TORREZ_CALLE_ALVARO_ARIEL` | Sugerencias | 15 |
| **Total** | | | **75** |

---

## 1. Lenguajes de programación del software

| Parte | Lenguaje | Tecnologías |
|---|---|---|
| Backend | **Java 21** | Spring Boot 4, Spring Data JPA, Spring Security, Maven |
| Frontend | **JavaScript** | Vue 3, Vite, Pinia, Vue Router, Axios, ApexCharts |
| Base de datos | **SQL** | PostgreSQL (Supabase) |

Las pruebas unitarias se implementaron en **Java**, el mismo lenguaje del backend.

---

## 2. Clases y métodos identificados para las pruebas (TDD)

Cada integrante tomó un módulo del backend de SmartCampus (crear, buscar, editar, eliminar) y lo implementó con TDD en una clase `...Service` sencilla, que guarda los datos en una lista en memoria en lugar de la base de datos. Las reglas y mensajes de error son los mismos del proyecto.

| Integrante | Clases | Basada en | Métodos |
|---|---|---|---|
| Alan Marquez | `Usuario`, `UsuarioService` | `UserService` | `crearUsuario`, `buscarPorId`, `editarUsuario`, `eliminarUsuario`, `cambiarEstado`, `cantidadUsuarios` |
| Luis Menchaca | `Evento`, `EventoService` | `EventService` | `crearEvento`, `buscarPorId`, `editarEvento`, `eliminarEvento`, `inscribir`, `cancelarInscripcion`, `cantidadEventos` |
| Yudith Noa | `Queja`, `QuejaService` | `ComplaintService` | `crearQueja`, `buscarPorId`, `listarPorEstudiante`, `ponerEnRevision`, `responder`, `cantidadQuejas` |
| Axl Severich | `Noticia`, `NoticiaService` | `NewsService` | `crearNoticia`, `buscarPorId`, `editarNoticia`, `publicarNoticia`, `eliminarNoticia`, `listarPublicadas`, `cantidadNoticias` |
| Alvaro Torrez | `Sugerencia`, `SugerenciaService` | `SuggestionService` | `crearSugerencia`, `buscarPorId`, `misSugerencias`, `eliminarSugerencia`, `responderSugerencia`, `cantidadSugerencias` |

---

## 3. Objetivo de cada clase y método

### Usuarios — `UsuarioService` (Alan Marquez Ancasi)
Administración de usuarios del sistema (estudiantes, publicadores y administradores).
- `crearUsuario(nombre, correo, rol)`: registra un usuario con estado `ACTIVO`. Error si el nombre está vacío o si el correo ya existe.
- `buscarPorId(id)`: retorna el usuario. Error `"Usuario no encontrado"`.
- `editarUsuario(id, nombre, correo)`: cambia nombre y correo. Error si el correo ya lo usa otro usuario.
- `eliminarUsuario(id, idAdmin)`: elimina el usuario. El administrador no puede eliminar su propia cuenta.
- `cambiarEstado(id, estado, idAdmin)`: cambia a `ACTIVO`, `INACTIVO` o `BLOQUEADO`.

### Eventos — `EventoService` (Luis Menchaca Rivero)
Gestión de eventos del campus y la inscripción de estudiantes.
- `crearEvento(nombre, idAutor, capacidad)`: crea el evento. Error si no tiene nombre o la capacidad es 0.
- `buscarPorId(id)`: retorna el evento. Error `"Evento no encontrado"`.
- `editarEvento(id, nuevoNombre, idUsuario)` / `eliminarEvento(id, idUsuario)`: solo el autor del evento puede editarlo o eliminarlo.
- `inscribir(idEvento, idEstudiante)`: inscribe al estudiante. Error si ya está inscrito o si el evento está lleno.
- `cancelarInscripcion(idEvento, idEstudiante)`: retira la inscripción. Error si no estaba inscrito.

### Quejas — `QuejaService` (Yudith Noa Vargas)
Quejas que los estudiantes envían a la universidad: `PENDIENTE → EN_REVISION → RESUELTO`.
- `crearQueja(idEstudiante, titulo, descripcion)`: crea la queja como `PENDIENTE`. Título y descripción obligatorios.
- `buscarPorId(id)`: retorna la queja. Error `"Queja no encontrada"`.
- `listarPorEstudiante(idEstudiante)`: lista solo las quejas de ese estudiante.
- `ponerEnRevision(id)`: cambia a `EN_REVISION`. Error si ya fue revisada.
- `responder(id, respuesta)`: guarda la respuesta del administrador y cambia a `RESUELTO`.

### Noticias — `NoticiaService` (Axl Severich Aramayo)
Noticias que escriben los publicadores: `BORRADOR → PUBLICADO`.
- `crearNoticia(titulo, contenido, idAutor)`: crea la noticia como `BORRADOR`. Título obligatorio.
- `buscarPorId(id)`: retorna la noticia. Error `"Noticia no encontrada"`.
- `editarNoticia`, `publicarNoticia`, `eliminarNoticia`: solo el autor de la noticia puede hacerlo.
- `listarPublicadas()`: retorna solo las noticias publicadas.

### Sugerencias — `SugerenciaService` (Alvaro Torrez Calle)
Sugerencias de los estudiantes para mejorar la universidad.
- `crearSugerencia(idEstudiante, categoria, texto)`: categoría `INFRAESTRUCTURA`, `TRAMITES`, `CLASES` u `OTRO`; texto obligatorio.
- `buscarPorId(id)`: retorna la sugerencia. Error `"Sugerencia no encontrada"`.
- `misSugerencias(idEstudiante)`: lista solo las sugerencias de ese estudiante.
- `eliminarSugerencia(id, idEstudiante)`: solo el dueño puede eliminarla.
- `responderSugerencia(id, respuesta)`: el administrador responde la sugerencia.

---

## 4. Framework de pruebas: JUnit 4

**JUnit 4** es el framework estándar de pruebas unitarias para Java. Se integra con Maven (plugin Surefire), con los IDEs (IntelliJ, Eclipse, VS Code) y con integración continua (Jenkins, GitHub Actions).

Elementos que usamos:
- `@Test`: marca un método como prueba unitaria.
- `assertEquals`, `assertNull`: verifican el resultado esperado.
- `@Rule ExpectedException`: verifica que un método lance una excepción.

Cada prueba tiene las 3 partes:

```java
@Test
public void crearUsuarioCorrectamente() throws Exception{

    //REQ: Al crear un usuario, se debe guardar con el nombre ingresado

    //1. Preparacion de la prueba
    UsuarioService service = new UsuarioService();

    //2. Logica de la prueba
    Usuario usuario = service.crearUsuario("Ana Perez", "ana@ucb.edu.bo", "ESTUDIANTE");

    //3. Verificacion o Assert
    assertEquals("Ana Perez",usuario.getNombre());
}
```

### Estructura

```
test/
├── pom.xml                          (proyecto padre, JUnit 4.13.2)
├── ejecutar_pruebas.cmd             (ejecuta las 75 pruebas y muestra el resumen por integrante)
├── MARQUEZ_ANCASI_ALAN_IVAN/        Usuario, UsuarioService + 15 archivos de prueba
├── MENCHACA_RIVERO_LUIS_ANDRES/     Evento, EventoService + 15 archivos de prueba
├── NOA_VARGAS_YUDITH/               Queja, QuejaService + 15 archivos de prueba
├── SEVERICH_ARAMAYO_AXL_KEVIN/      Noticia, NoticiaService + 15 archivos de prueba
└── TORREZ_CALLE_ALVARO_ARIEL/       Sugerencia, SugerenciaService + 15 archivos de prueba
```

Cada carpeta: `src/main/java/com/ucb/tdd/` (clases) y `src/test/java/com/ucb/tdd/` (una prueba por archivo, ej. `CrearUsuarioCorrectamenteTest.java`).

### Ejecutar las pruebas

Requisitos: Java 17+ y Maven.

En Windows, doble clic o desde `cmd`:

```
test\ejecutar_pruebas.cmd
```

Con Maven, desde la carpeta `test/`:

```bash
mvn test                                                                     # las 75 pruebas
mvn test -pl MARQUEZ_ANCASI_ALAN_IVAN                                        # solo las de un integrante
mvn test -pl MARQUEZ_ANCASI_ALAN_IVAN -Dtest=CrearUsuarioCorrectamenteTest   # una sola prueba
```

Resultado: `Tests run: 75, Failures: 0, Errors: 0, Skipped: 0` - `BUILD SUCCESS`.
