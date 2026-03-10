// SISTEA DE CALIFICACION 
// Desarrolla un programa que solicite al usuario 5 notas de un estudiante 

import java.util.Scanner;

public class ejercicioUno {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        double nota, suma = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Ingrese la nota " + i + ": ");
            nota = scanner.nextDouble();
            suma += nota;
        }

        double promedio = suma / 5;

        System.out.println("Promedio: " + promedio);

        if (promedio >= 4.5) {
            System.out.println("Excelente");
        } else if (promedio >= 4.0) {
            System.out.println("Sobresaliente");
        } else if (promedio >= 3.0) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }
    }
}
