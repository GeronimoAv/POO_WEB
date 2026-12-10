// Servidor web mínimo con Node.js, sin dependencias externas.
// Ejecutar en esta carpeta:  node servidor.js
// Abrir en el navegador:     http://localhost:3000

const http = require("node:http");
const fs = require("node:fs");

// Si no estás en la carpeta correcta, avisa en vez de fallar raro.
if (!fs.existsSync("public/index.html")) {
  console.log("No encuentro public/. Ejecuta desde la carpeta Code/http.");
  process.exit(1);
}

// Lee un archivo como texto. Para la demo, de forma simple y bloqueante.
const leer = (archivo) => fs.readFileSync(archivo, "utf8");

const servidor = http.createServer((peticion, respuesta) => {
  const ruta = peticion.url;

  let codigo, tipo, cuerpo;

  // Decide qué responder según la ruta que pidió el navegador.
  switch (ruta) {
    case "/":
      codigo = 200; tipo = "text/html; charset=utf-8";
      cuerpo = leer("public/index.html");
      break;
    case "/estilos.css":
      codigo = 200; tipo = "text/css";
      cuerpo = leer("public/estilos.css");
      break;
    case "/app.js":
      codigo = 200; tipo = "application/javascript";
      cuerpo = leer("public/app.js");
      break;
    case "/api/saludo":
      codigo = 200; tipo = "application/json";
      cuerpo = JSON.stringify({ mensaje: "Hola desde el servidor" });
      break;
    default:
      codigo = 404; tipo = "text/plain; charset=utf-8"; cuerpo = "No encontrado";
  }

  // Respuesta HTTP: código + Content-Type + cuerpo.
  respuesta.writeHead(codigo, { "Content-Type": tipo });
  respuesta.end(cuerpo);

  // Log del servidor: igual que Method + Status en DevTools.
  console.log(`${peticion.method} ${ruta} -> ${codigo}`);
});

servidor.listen(3000, () => {
  console.log("Servidor en http://localhost:3000  (Ctrl+C para parar)");
});
