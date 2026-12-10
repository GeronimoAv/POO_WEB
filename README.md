# Clase de POO y programación web

Material de una clase introductoria: programación orientada a objetos con
Java y el funcionamiento básico de una petición HTTP.

## Estructura

```text
├── Code
│   ├── http
│   │   ├── public
│   │   │   ├── app.js
│   │   │   ├── estilos.css
│   │   │   └── index.html
│   │   ├── README.md
│   │   └── servidor.js
│   └── POO
│       ├── basico
│       │   ├── CarroBasico.java
│       │   └── README.md
│       └── carro_complejo
│           ├── Carro.java
│           ├── Main.java
│           └── README.md
└── presentacion
    └── POO_WEB.pdf
```

| Carpeta | Qué contiene |
|---|---|
| `Code/POO/basico/` | La analogía del carro en versión mínima: clase, atributos, constructor, métodos y objetos. |
| `Code/POO/carro_complejo/` | La misma analogía con encapsulación, reglas de negocio y getters. |
| `Code/http/` | Servidor HTTP mínimo en Node, con página estática y una ruta de API. |
| `presentacion/` | Diapositivas de la clase. |

En la raíz están este `README.md` y el `.gitignore` del repositorio.

## POO (Java)

Dos ejemplos que construyen la misma analogía en dos niveles:

- `CarroBasico`: el plano del carro y dos objetos independientes. Introduce
  clase, atributos, constructor, métodos y objeto.
- `Carro`: el mismo carro con atributos `private`, constructor de tres datos,
  reglas (no acelerar apagado, no apagar en movimiento, no velocidad negativa)
  y getters sin setters.

Compilar y ejecutar desde cada carpeta:

```bash
# Básico
cd Code/POO/basico
javac --release 17 -d out CarroBasico.java
java -cp out CarroBasico

# Complejo
cd Code/POO/carro_complejo
javac --release 17 -d out *.java
java -cp out Main
```

El detalle de cada ejemplo está en
[basico/README.md](Code/POO/basico/README.md) y
[carro_complejo/README.md](Code/POO/carro_complejo/README.md).

## Programación web (Node.js)

`Code/http/servidor.js` es un servidor con el módulo `node:http`, sin
dependencias externas. Sirve los archivos de `public/` y expone `GET /api/saludo`.
La prueba de concepto muestra:

- peticiones: el navegador pide el HTML y este pide el CSS y el JS;
- métodos: todas las rutas responden a `GET`;
- códigos de estado: `200` para lo que existe, `404` para lo que no;
- el `fetch` del botón trae JSON sin recargar la página;
- cada petición se imprime en la consola del servidor.

```bash
cd Code/http
node servidor.js
```

Abrir <http://localhost:3000>. El guion de la demo, las rutas y los conceptos
están en [http/README.md](Code/http/README.md).

## Presentación

[presentacion/POO_WEB.pdf](presentacion/POO_WEB.pdf)

## Requisitos

| Herramienta | Versión | Para |
|---|---|---|
| JDK | 17 o superior | Compilar y ejecutar los ejemplos de POO |
| Node.js | 18 o superior | Ejecutar el servidor HTTP |

No se usan dependencias externas: no hace falta Maven, Gradle ni `npm install`.
