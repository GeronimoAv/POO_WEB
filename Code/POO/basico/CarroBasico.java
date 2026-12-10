
public class CarroBasico {

    // 1) ATRIBUTOS: las características de CADA carro
    String marca;      // "Mazda", "Renault"...
    int velocidad;     // km/h


    // 2) CONSTRUCTOR: la fábrica. Se ejecuta en cada "new".
    //    Obliga a dar la marca y deja el carro detenido.
    public CarroBasico(String marca) {
        this.marca = marca;      // this.marca = atributo; marca = parámetro
        this.velocidad = 0;      // todo carro nace detenido
    }


    // 3) MÉTODOS: las acciones que el carro sabe hacer
    void acelerar() {
        velocidad = velocidad + 10;   // sube 10 km/h
    }

    void mostrar() {
        System.out.println(marca + " va a " + velocidad + " km/h");
    }


    // 4) main: aquí se crean los OBJETOS (carros reales)
    public static void main(String[] args) {

        // El constructor pide la marca: ya no hay que asignarla después.
        CarroBasico mazda = new CarroBasico("Mazda");       // objeto 1
        CarroBasico renault = new CarroBasico("Renault");   // objeto 2

        // Esto ya NO compila: al declarar un constructor con parámetros,
        // Java deja de generar el constructor vacío.
        //   CarroBasico sinMarca = new CarroBasico();

        mazda.mostrar();
        renault.mostrar();

        mazda.acelerar();          // el Mazda sube a 10
        mazda.acelerar();          // y luego a 20

        mazda.mostrar();           // Mazda: 20
        renault.mostrar();         // Renault: sigue en 0
    }
}