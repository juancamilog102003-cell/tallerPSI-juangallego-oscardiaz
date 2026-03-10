//Adivinar el número
// 
import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int numeroSecreto = 25;
        int intento;
        int contador = 0;

        do {

            System.out.print("Adivina el número: ");
            intento = scanner.nextInt();

            contador++;

            if (intento > numeroSecreto) {
                System.out.println("El número es menor");
            } else if (intento < numeroSecreto) {
                System.out.println("El número es mayor");
            }

        } while (intento != numeroSecreto);

        System.out.println("Correcto. Intentos: " + contador);
    }
}
