//conteo de numeros positivos y negativos 
// 
import java.util.Scanner;

public class ejercicioCuatro {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int positivos = 0, negativos = 0, ceros = 0;
        int contador = 0;

        while (contador < 10) {

            System.out.print("Ingrese un número: ");
            int numero = scanner.nextInt();

            if (numero > 0) {
                positivos++;
            } else if (numero < 0) {
                negativos++;
            } else {
                ceros++;
            }

            contador++;
        }

        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Ceros: " + ceros);
    }
}
