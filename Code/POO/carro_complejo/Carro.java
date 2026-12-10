/**
 * =====================================================================
 *  CLASE  ->  EL PLANO DEL CARRO
 *
 *  Este archivo NO es un carro: es el DISEÑO (el plano de la fábrica).
 *  Define que TODO carro tendrá:
 *      - color, marca, modelo, velocidad  -> ATRIBUTOS
 *      - acelerar, frenar, encender, apagar -> MÉTODOS
 * =====================================================================
 */
public class Carro {

    // ------------------------------------------------------------------
    // ATRIBUTOS (las características de cada carro)
    // "private" = encapsulados: solo esta clase los modifica directamente
    // ------------------------------------------------------------------
    private String marca;
    private String modelo;
    private String color;
    private int velocidad;          // en km/h
    private boolean encendido;

    // ------------------------------------------------------------------
    // CONSTRUCTOR: es la "fábrica". Recibe los datos y crea un carro real.
    // ------------------------------------------------------------------
    public Carro(String marca, String modelo, String color) {
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.velocidad = 0;          // todo carro nace detenido
        this.encendido = false;      // y apagado
    }

    // ------------------------------------------------------------------
    // MÉTODOS (las acciones que el carro sabe hacer)
    // ------------------------------------------------------------------
    public void encender() {
        if (encendido) {
            System.out.println("  El " + marca + " ya estaba encendido.");
            return;
        }
        encendido = true;
        System.out.println("  El " + marca + " " + modelo + " arrancó.");
    }

    public void apagar() {
        if (!encendido) {
            System.out.println("  El " + marca + " ya estaba apagado.");
            return;
        }
        if (velocidad > 0) {
            System.out.println("  No puedes apagar el " + marca
                    + " yendo a " + velocidad + " km/h. Frena primero.");
            return;
        }
        encendido = false;
        System.out.println("  El " + marca + " se apagó.");
    }

    public void acelerar(int kmh) {
        if (!encendido) {
            System.out.println("  El " + marca + " está apagado: no puede acelerar.");
            return;
        }
        velocidad += kmh;
        System.out.println("  El " + marca + " aceleró " + kmh
                + " km/h -> ahora va a " + velocidad + " km/h.");
    }

    public void frenar(int kmh) {
        if (!encendido) {
            System.out.println("  El " + marca + " está apagado.");
            return;
        }
        velocidad -= kmh;
        if (velocidad < 0) {
            velocidad = 0;           // no existe velocidad negativa
        }
        System.out.println("  El " + marca + " frenó " + kmh
                + " km/h -> ahora va a " + velocidad + " km/h.");
    }

    public void mostrarEstado() {
        System.out.println("  [" + marca + " " + modelo + " " + color + "] "
                + (encendido ? "encendido" : "apagado")
                + ", velocidad: " + velocidad + " km/h");
    }

    // ------------------------------------------------------------------
    // GETTERS: forma controlada de leer los atributos privados
    // ------------------------------------------------------------------
    public String getMarca()      { return marca; }
    public String getModelo()     { return modelo; }
    public String getColor()      { return color; }
    public int getVelocidad()     { return velocidad; }
    public boolean isEncendido()  { return encendido; }
}
