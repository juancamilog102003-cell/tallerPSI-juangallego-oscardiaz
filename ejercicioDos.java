//MENU DE OPERACIONES MATEMATICAS
// 

import java.util.Scanner;

public class ejercicioDos {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        int opcion;
        float numeroUno = 0, numeroDos = 0, resultado;

        do {
            System.out.println("----- MENÚ DE OPERACIONES -----");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Salir");
            System.out.print("Elija una opción: ");
            
            opcion = scanner.nextInt();

            if (opcion >= 1 && opcion <= 4) {
                System.out.print("Ingrese el primer número: ");
                numeroUno = scanner.nextFloat();

                System.out.print("Ingrese el segundo número: ");
                numeroDos = scanner.nextFloat();
            }

            switch (opcion) {
                case 1:
                    resultado = numeroUno + numeroDos;
                    System.out.println("Resultado: " + resultado);
                    break;

                case 2:
                    resultado = numeroUno - numeroDos;
                    System.out.println("Resultado: " + resultado);
                    break;

                case 3:
                    resultado = numeroUno * numeroDos;
                    System.out.println("Resultado: " + resultado);
                    break;

                case 4:
                    
                    resultado = numeroUno / numeroDos;
                    System.out.println("Resultado: " + resultado);
                    break;
                

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida");
            }

        } while (opcion != 5);

        scanner.close();
    }
}
