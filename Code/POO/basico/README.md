# Ejemplo básico de POO: el carro (con constructor)

Versión **mínima** de la analogía, ahora **con constructor**: el carro no
nace vacío, se fabrica con su marca puesta. Sigue sin `private`, sin getters
y sin `if`, para no tapar la idea principal con detalles.

## Los conceptos

| Concepto | Qué es | Dónde está en el código |
|---|---|---|
| **Clase** | El plano o diseño. No es un carro: es la idea de carro. | `public class CarroBasico { ... }` |
| **Atributos** | Las características que tendrá todo carro. | `String marca;` y `int velocidad;` |
| **Constructor** | La fábrica: crea el carro con sus datos iniciales. | `public CarroBasico(String marca) { ... }` |
| **Métodos** | Las acciones que el carro sabe hacer. | `acelerar()` y `mostrar()` |
| **Objeto** | Un carro real creado a partir del plano. | `new CarroBasico("Mazda")` |

## Línea por línea

```java
public class CarroBasico {
```
Aquí empieza **el plano**. Todo lo que va dentro de estas llaves es el
diseño de un carro. Aún no existe ningún carro.

```java
    String marca;
    int velocidad;
```
Los **atributos**: "todo carro tendrá una marca y una velocidad".
Son variables que viven dentro de cada objeto.

```java
    public CarroBasico(String marca) {
        this.marca = marca;
        this.velocidad = 0;
    }
```
El **constructor**. Se reconoce porque tiene el **mismo nombre que la clase**
y no devuelve nada (ni siquiera `void`). Se ejecuta automáticamente en cada
`new` y hace dos cosas:

- guarda la marca que llega como **parámetro** en el atributo del objeto;
- fija `velocidad = 0`, porque todo carro nace detenido.

`this.marca` es el atributo del objeto; `marca` (sin `this`) es el parámetro
que llegó. Se llaman igual, así que `this` desambigua.

```java
    void acelerar() {
        velocidad = velocidad + 10;
    }
```
Un **método**: la acción "acelerar". Trabaja con `velocidad`, un atributo del
mismo objeto. No recibe nada y no devuelve nada (`void`).

```java
    CarroBasico mazda = new CarroBasico("Mazda");
```
**Aquí nace el objeto.** `new` llama al constructor: crea el carro y le pasa
`"Mazda"`. La variable `mazda` guarda el objeto resultante.

```java
    mazda.acelerar();
```
Llamamos al método **sobre el objeto mazda**. Solo el Mazda acelera.

```java
    renault.mostrar();   // Renault: sigue en 0
```
El Renault es **otro objeto**, con sus propios atributos. Que el Mazda
acelere no lo afecta. Ese es el corazón de la POO.

## Qué cambió respecto a la versión sin constructor

| Antes (sin constructor) | Ahora (con constructor) |
|---|---|
| `new CarroBasico()` | `new CarroBasico("Mazda")` |
| `mazda.marca = "Mazda";` (a mano, después) | La marca llega en el `new` |
| Olvidar la marca dejaba el carro con `marca = null` | **Imposible** crear un carro sin marca |
| `velocidad = 0` era solo el valor por defecto de Java | El constructor lo **garantiza** explícitamente |

Dato clave: al declarar un constructor con parámetros, Java **deja de
generar** el constructor vacío. Por eso `new CarroBasico()` ya **no compila**.
Es intencional: obliga a dar la marca.

## Salida real

```
Mazda va a 0 km/h
Renault va a 0 km/h
Mazda va a 20 km/h
Renault va a 0 km/h
```

La última línea es la que vale para enseñar: **el Mazda aceleró dos veces y
el Renault siguió en 0**. Mismo plano, objetos independientes.

## Cómo ejecutarlo

Desde la carpeta `basico/`:

```bash
javac --release 17 -d out CarroBasico.java
java -cp out CarroBasico
```

> `--release 17` le dice a `javac` que genere bytecode compatible con tu
> Java 17. Si tu `javac` coincide con tu `java`, puedes usar solo `javac`.

En VS Code: abre el archivo y pulsa **Run** sobre el `main`, o `Ctrl+F5`.

## Lo que todavía falta (y por qué está en `../carro_complejo/`)

- `private` + getters: hoy cualquiera puede hacer `mazda.velocidad = 999`.
- Reglas (`if`): hoy se puede acelerar con el carro apagado o ir a velocidad
  negativa; en `carro_complejo` ya no.
- Más datos en el constructor: el complejo pide marca, modelo y color.

## Ejercicios propuestos

1. **Fácil** — Añade `color` como atributo y como parámetro del constructor.
   Crea el Mazda rojo y el Renault azul.
2. **Fácil** — Añade un método `frenar()` que reste 10 km/h, sin bajar de 0.
   (Pista: hace falta un `if`; compara con `carro_complejo`.)
3. **Medio** — Elimina la línea `this.velocidad = 0;` y comprueba que el
   programa funciona igual. ¿Por qué? ¿Qué pasaría con un `boolean`?
4. **Medio** — Intenta crear `new CarroBasico()` y lee el error del
   compilador. Explica con tus palabras por qué ocurre.

## Para deshacer

Solo se modificó `CarroBasico.java` y este `README.md`. Si tienes la versión
anterior en algún lado, cópiala encima; no hay git en esta carpeta.
