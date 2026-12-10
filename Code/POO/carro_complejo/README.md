# Carro "complejo" — POO con constructor y encapsulación

Segunda versión de la analogía del carro. Sigue siendo el mismo plano
(`Carro`) y los mismos objetos (`new Carro(...)`), pero ahora con las
**tres piezas que le faltaban al ejemplo básico**:

1. un **constructor** que obliga a nacer con datos,
2. **encapsulación** (`private`), para que nadie toque el estado a mano,
3. **reglas** (`if`), para que el objeto se comporte como un carro real.

## Comparación con el ejemplo básico

| Pieza | `basico/` | `carro_complejo/` |
|---|---|---|
| Clase, atributos, métodos, objetos | sí | sí |
| Asignar datos | `mazda.marca = "Mazda"` desde fuera | `new Carro("Mazda", "3", "rojo")` |
| Acceso a atributos | público (cualquiera los cambia) | `private` + getters |
| Estado inicial | valores por defecto de Java | fijados en el constructor |
| Reglas de negocio | ninguna | no acelerar si está apagado, no apagar en movimiento, no velocidad negativa |
| Archivos | 1 | 2 |

## Estructura

```
carro_complejo/
├── Carro.java   ← la CLASE: el plano (atributos + constructor + métodos)
├── Main.java    ← el PROGRAMA: crea los OBJETOS y los usa
└── README.md    ← este archivo
```

`Carro.java` no se ejecuta solo: es una definición. El punto de entrada es
`Main.main`.

## Los conceptos, uno por uno

### 1. Clase (el plano)

```java
public class Carro {
```

El diseño de todo carro. No ocupa memoria por sí mismo: es la plantilla.
Todo lo que está entre las llaves es lo que **todo** carro tendrá.

### 2. Atributos (las características)

```java
private String marca;
private String modelo;
private String color;
private int velocidad;      // km/h
private boolean encendido;
```

`private` significa **encapsulación**: estos campos solo se pueden leer o
modificar desde dentro de la propia clase. Desde `Main` ya no vale
`mazda.velocidad = 999;`. La clase decide cómo cambia su estado.

**Por qué importa:** sin `private`, cualquiera podría poner una velocidad
imposible y el objeto dejaría de ser confiable. Con `private`, el único
camino para cambiar la velocidad es `acelerar()` / `frenar()`, que sí
respetan las reglas.

### 3. Constructor (la fábrica)

```java
public Carro(String marca, String modelo, String color) {
    this.marca = marca;
    this.modelo = modelo;
    this.color = color;
    this.velocidad = 0;
    this.encendido = false;
}
```

Se ejecuta **una sola vez**, justo en el `new`. Tres cosas que hace:

- **Exige** los datos obligatorios: no se puede crear un carro sin marca.
- **Garantiza el estado inicial**: todo carro nace apagado y a 0 km/h.
- **Evita olvidos**: ya no hay que acordarse de asignar tres campos a mano.

`this.marca` es el atributo del objeto; `marca` (sin `this`) es el parámetro
que llegó. El `this` desambigua cuando se llaman igual.

> Nota: al declarar este constructor, Java **deja de generar** el constructor
> vacío. Por eso `new Carro()` ya no compila: ahora hay que dar los tres datos.

### 4. Métodos (las acciones)

| Método | Qué hace | Regla que aplica |
|---|---|---|
| `encender()` | Pasa `encendido` a `true` | Si ya estaba encendido, avisa y no hace nada |
| `apagar()` | Pasa `encendido` a `false` | No permite apagar si `velocidad > 0` |
| `acelerar(int kmh)` | Suma km/h a la velocidad | No permite acelerar si está apagado |
| `frenar(int kmh)` | Resta km/h a la velocidad | Si el resultado es negativo, lo deja en 0 |
| `mostrarEstado()` | Imprime marca, modelo, color, estado y velocidad | — |

Esos `if` son la diferencia entre "un montón de variables" y "un objeto que
se comporta como el carro del mundo real". A esto se le llama **invariantes
del objeto**: condiciones que la clase se encarga de mantener siempre ciertas.

Ejemplo de guarda temprana:

```java
public void acelerar(int kmh) {
    if (!encendido) {
        System.out.println("  El " + marca + " está apagado: no puede acelerar.");
        return;                  // sale del método sin tocar la velocidad
    }
    velocidad += kmh;
    ...
}
```

### 5. Getters (leer sin dejar escribir)

```java
public String getMarca()     { return marca; }
public int getVelocidad()    { return velocidad; }
public boolean isEncendido() { return encendido; }
```

Son métodos públicos que **solo devuelven** el valor. Así `Main` puede
consultar los datos sin poder modificarlos. (Los booleanos usan `is...` por
convención: `isEncendido()`, no `getEncendido()`.)

**Lo que no hay:** setters. La velocidad no se "setea" desde fuera; se cambia
acelerando o frenando. Si existiera `setVelocidad(1000)`, la encapsulación
no serviría de nada.

### 6. Objeto (un carro real)

```java
Carro mazda   = new Carro("Mazda", "3", "rojo");
Carro renault = new Carro("Renault", "Logan", "azul");
```

Dos llamadas al mismo constructor producen dos objetos **independientes**,
cada uno con su propio estado. Al final del programa el Mazda está a 0 km/h y
apagado, y el Renault a 15 km/h y encendido: nada se comparte.

## Recorrido del `main`

1. Crea el Mazda (rojo) y el Renault (azul), ambos apagados a 0 km/h.
2. El vecino enciende el Mazda, acelera 40 y luego 20 → 60 km/h.
3. El amigo enciende el Renault y acelera 15 → 15 km/h. **El Mazda no cambia.**
4. Muestra el estado de los dos.
5. El vecino frena 60 (queda a 0) y ahí sí puede apagarlo.

Salida real:

```text
== Dos OBJETOS distintos salidos del MISMO plano ==
  [Mazda 3 rojo] apagado, velocidad: 0 km/h
  [Renault Logan azul] apagado, velocidad: 0 km/h

== El vecino usa su carro ==
  El Mazda 3 arrancó.
  El Mazda aceleró 40 km/h -> ahora va a 40 km/h.
  El Mazda aceleró 20 km/h -> ahora va a 60 km/h.
  [Mazda 3 rojo] encendido, velocidad: 60 km/h

== El amigo usa el suyo (¡no afecta al del vecino!) ==
  El Renault Logan arrancó.
  El Renault aceleró 15 km/h -> ahora va a 15 km/h.
  [Renault Logan azul] encendido, velocidad: 15 km/h

== Estado final de cada objeto ==
  [Mazda 3 rojo] encendido, velocidad: 60 km/h
  [Renault Logan azul] encendido, velocidad: 15 km/h

== El vecino frena y apaga el Mazda ==
  El Mazda frenó 60 km/h -> ahora va a 0 km/h.
  El Mazda se apagó.
  [Mazda 3 rojo] apagado, velocidad: 0 km/h
```

## Cómo ejecutarlo

Desde esta carpeta (`codigos/carro_complejo`):

```bash
javac --release 17 -d out *.java
java -cp out Main
```

`--release 17` genera bytecode compatible con tu Java 17. `-d out` guarda los
`.class` en `out/` en vez de ensuciar la carpeta.

En VS Code: abre `Main.java` y pulsa **Run** sobre el `main` (o `Ctrl+F5`).
Si aparece `ClassNotFoundException`, usa *Java: Clean Java Language Server
Workspace* y recarga.

## Cosas que la clase todavía NO hace

Ideas para comprobarlo tú mismo y para el siguiente nivel:

- **`toString()`**: hoy `System.out.println(mazda)` imprime algo como
  `Carro@1b6d3586`. Sobrescribirlo lo haría legible.
- **`equals()`**: `mazda == otroMazda` compara referencias, no contenido.
- **Validación de entrada**: `acelerar(-50)` resta velocidad. Falta rechazar
  números negativos.
- **Límite máximo**: nada impide ir a 10.000 km/h.
- **`enum` para el color** o la marca, en vez de `String` libre (evita "rojo",
  "Rojo", "ROJO").
- **`record`** (Java 16+): para datos inmutables, evita escribir constructor y
  getters a mano.
- **Herencia**: `Vehiculo` → `Carro`, `Moto`, `Camion`.

## Ejercicios propuestos

1. **Fácil** — Añade `getColor()` y úsalo en `Main` para imprimir "El carro del
   vecino es rojo".
2. **Fácil** — Impide apagar un carro ya apagado sin imprimir nada (o devuelve
   un `boolean`).
3. **Medio** — Añade un límite de 120 km/h: si al acelerar se pasa, deja la
   velocidad en 120 y avisa.
4. **Medio** — Rechaza `kmh <= 0` en `acelerar` y `frenar`.
5. **Difícil** — Añade un `deposito` de combustible: acelerar consume, y sin
   combustible no acelera. ¿Qué atributo nuevo necesitas y en qué método lo
   descuentas?

## Para deshacer

Todo está en un solo archivo nuevo (`README.md`). Bórralo con:

```bash
rm codigos/carro_complejo/README.md
```
