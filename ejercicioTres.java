//TABLA DE MULTIPLICAR 
// 
import java.util.Scanner;

public class ejercicioTres {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int numeroUno = scanner.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(numeroUno + " x " + i + " = " + (numeroUno * i));
        }
    }
}
