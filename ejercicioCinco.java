//CAJERO AUTOMATICO
// 

import java.util.Scanner;

public class ejercicioCinco {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double saldo = 1000000;
        int opcion;

        do {
            System.out.println("-----BANCOLOMBIA-----");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Depositar dinero");
            System.out.println("4. Salir");

            opcion = scanner.nextInt();

            switch (opcion) {

                case 1:
                    System.out.println("Saldo actual: " + saldo);
                    break;

                case 2:
                    System.out.print("Cantidad a retirar: ");
                    double retiro = scanner.nextDouble();

                    if (retiro <= saldo) {
                        saldo -= retiro;
                        System.out.println("Retiro exitoso");
                    } else {
                        System.out.println("Saldo insuficiente");
                    }
                    break;

                case 3:
                    System.out.print("Cantidad a depositar: ");
                    double deposito = scanner.nextDouble();
                    saldo += deposito;
                    break;
            }

        } while (opcion != 4);
    }
}