/**
 * =====================================================================
 *  PROGRAMA  ->  LA FÁBRICA / EL USUARIO
 *
 *  Aquí se crean OBJETOS: cada "new Carro(...)" es un carro real
 *  que salió del plano (la clase Carro).
 * =====================================================================
 */
public class Main {

    public static void main(String[] args) {

        // OBJETO 1: el Mazda rojo de tu vecino
        Carro mazda = new Carro("Mazda", "3", "rojo");

        // OBJETO 2: el Renault azul de tu amigo
        Carro renault = new Carro("Renault", "Logan", "azul");

        System.out.println("== Dos OBJETOS distintos salidos del MISMO plano ==");
        mazda.mostrarEstado();
        renault.mostrarEstado();

        System.out.println("\n== El vecino usa su carro ==");
        mazda.encender();
        mazda.acelerar(40);
        mazda.acelerar(20);
        mazda.mostrarEstado();

        System.out.println("\n== El amigo usa el suyo (¡no afecta al del vecino!) ==");
        renault.encender();
        renault.acelerar(15);
        renault.mostrarEstado();

        System.out.println("\n== Estado final de cada objeto ==");
        mazda.mostrarEstado();
        renault.mostrarEstado();

        System.out.println("\n== El vecino frena y apaga el Mazda ==");
        mazda.frenar(60);
        mazda.apagar();
        mazda.mostrarEstado();
    }
}
