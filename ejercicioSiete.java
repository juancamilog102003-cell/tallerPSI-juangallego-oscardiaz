//NUMERO MAYOR Y MENOR

import java.util.Scanner;

public class ejercicioSiete {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int num, mayor = Integer.MIN_VALUE, menor = Integer.MAX_VALUE;

        for (int i = 1; i <= 10; i++) {

            System.out.print("Ingrese número: ");
            num = scanner.nextInt();

            if (num > mayor) {
                mayor = num;
            }

            if (num < menor) {
                menor = num;
            }
        }

        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);
    }
}