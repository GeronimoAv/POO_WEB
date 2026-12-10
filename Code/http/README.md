# Demo HTTP con Node.js

Servidor web mínimo para explicar, en 5 minutos, cómo viajan las peticiones
HTTP. Todo cabe en un archivo (`servidor.js`) y **no usa dependencias**: solo
módulos que vienen con Node. No hay `npm install`.

## Qué se puede ver

- Al abrir la página, el navegador hace **tres peticiones**: el HTML, el CSS y
  el JS (porque el HTML los pide con `<link>` y `<script>`).
- El botón hace un `fetch('/api/saludo')` y pinta JSON **sin recargar**.
- Una ruta inventada devuelve **404**.
- Cada petición también se ve en la consola del servidor.

## Requisitos

- Node.js 18 o superior (probado con Node 22).
- Nada más. Sin npm, sin frameworks, sin base de datos.

## Estructura

```
http/
├── servidor.js          ← el servidor: rutas, códigos y Content-Type
├── public/
│   ├── index.html       ← la página
│   ├── estilos.css      ← el estilo (fondo oscuro, proyectable)
│   └── app.js           ← el fetch del botón
└── README.md            ← este archivo
```

`public/` es la carpeta de **archivos estáticos**: el servidor los sirve tal
cual los lee del disco.

## Cómo ejecutarlo

```bash
cd Code/http
node servidor.js
```

Luego abre <http://localhost:3000>.

Detente con `Ctrl+C`. **Importante:** ejecutarlo desde `Code/http`, porque el
servidor busca `public/` en el directorio actual. Si no lo encuentra, imprime:

```
No encuentro public/. Ejecuta desde la carpeta Code/http.
```

## Rutas

| Ruta | Código | Content-Type | Cuerpo |
|---|---|---|---|
| `GET /` | 200 | `text/html; charset=utf-8` | `public/index.html` |
| `GET /estilos.css` | 200 | `text/css` | `public/estilos.css` |
| `GET /app.js` | 200 | `application/javascript` | `public/app.js` |
| `GET /api/saludo` | 200 | `application/json` | `{"mensaje":"Hola desde el servidor"}` |
| cualquier otra | 404 | `text/plain; charset=utf-8` | `No encontrado` |

Las rutas se deciden en el `switch` de `servidor.js`. Para añadir una, agrega
un `case`.

## Guion de la demo (5 minutos)

1. **0:00** — `node servidor.js` y abrir `http://localhost:3000`.
2. **0:20** — DevTools → **Network** → recargar (`Ctrl+R`). Se ven 3 filas:
   `localhost` (el HTML), `estilos.css` y `app.js`. Señalar **Method: GET** y
   **Status: 200**.
3. **1:30** — Clic en la fila del HTML → pestaña **Headers**: muestra la
   *Request* (método + ruta) y la *Response* (status + `Content-Type`).
4. **2:00** — Abrir `http://localhost:3000/noexiste`: **404**. Volver y mirar
   la nueva fila en Network.
5. **2:45** — Volver a `/` y pulsar **“Pedir datos a la API”**: nueva fila
   `GET /api/saludo` → 200, Type `fetch`/`json`; el texto cambia **sin
   recargar**.
6. **3:45** — Mirar la consola donde corre el servidor: una línea por petición.
7. **4:15** — Cierre: el navegador pide; el servidor responde con **código +
   tipo + cuerpo**.

## Qué mirar en DevTools → Network

| Columna | Qué enseña |
|---|---|
| **Name** | La ruta pedida (`/`, `/estilos.css`, `/api/saludo`) |
| **Method** | El verbo HTTP: `GET` en todas estas rutas |
| **Status** | El código: `200` OK, `404` no encontrado |
| **Type** | El tipo de contenido (`document`, `stylesheet`, `script`, `fetch`) |
| **Size / Time** | Cuánto pesa y cuánto tardó (para hablar de rendimiento) |

Si haces clic en una fila, en **Headers** están las cabeceras reales: ahí se ve
el `Content-Type` que puso el servidor.

## Conceptos que aparecen en el código

| Concepto | Dónde |
|---|---|
| Cliente / servidor | Navegador ↔ `servidor.js` |
| Petición: método + ruta | `peticion.method` y `peticion.url` |
| Rutas (endpoints) | El `switch` |
| Código de estado | El argumento de `respuesta.writeHead(...)` |
| `Content-Type` | El objeto de cabeceras de `writeHead` |
| Recurso estático | `leer("public/...")` |
| API | `/api/saludo`: el JSON se genera en memoria, no es un archivo |
| El HTML pide más archivos | `<link>` y `<script>` en `index.html` |
| `fetch` sin recargar | `public/app.js` |
| Log del servidor | `console.log` al final del handler |

## Salida de la consola

```
Servidor en http://localhost:3000  (Ctrl+C para parar)
GET / -> 200
GET /estilos.css -> 200
GET /app.js -> 200
GET /api/saludo -> 200
GET /noexiste -> 404
```

## Cosas que aparecen solas (y sirven para explicar)

- **`GET /favicon.ico -> 404`**: lo pide el navegador por su cuenta. Perfecto
  para decir que no todo 404 es culpa de uno.
- **`(disk cache)` / `(memory cache)`** en la columna Size: el navegador
  reutiliza el CSS/JS. Marca **Disable cache** en Network para ver siempre 200.
- **`/api/saludo?algo=1` devuelve 404**: el servidor compara la URL completa,
  sin separar la query string. Es una limitación conocida de esta demo.
- **`/index.html` devuelve 404**: solo existe la ruta `/`. Es a propósito,
  para mostrar la diferencia entre "la raíz" y "el archivo".

## Problemas comunes

| Síntoma | Causa y solución |
|---|---|
| `EADDRINUSE: address already in use :::3000` | Ya hay algo en el puerto 3000. Cierra el otro proceso o cambia `3000` en `servidor.js` |
| `No encuentro public/.` | Estás en otra carpeta. Entra a `Code/http` y repite |
| La página se ve sin estilos o el botón no hace nada | Estás abriendo el archivo con `file://` en vez de `http://localhost:3000`; con doble clic no hay HTTP |

## Ejercicios

1. **Fácil** — Cambia el mensaje de `/api/saludo` y recarga el botón.
2. **Fácil** — Añade `GET /api/hora` que devuelva la hora actual en JSON
   (`new Date().toISOString()`).
3. **Medio** — Añade una página nueva (`public/acerca.html`) con su `case` y su
   `Content-Type`.
4. **Medio** — Devuelve **405** si el método no es `GET` (pista: compara
   `peticion.method`).

## Limitaciones (a propósito)

- Solo responde a las rutas listadas: no sirve cualquier archivo de `public/`.
- No valida métodos: un `POST /` también recibe el HTML con 200.
- Lee los archivos de forma bloqueante (`readFileSync`), sin caché ni compresión.
- Sin HTTPS, sin autenticación y sin manejo de errores de disco.
- Todo en el puerto 3000, sin configuración.

Para una app real se usa un framework (Express, Fastify), un servidor como
nginx delante, o ambos. Aquí el objetivo es ver el HTTP, no construir producto.

## Para deshacer

```bash
rm Code/http/README.md
```
