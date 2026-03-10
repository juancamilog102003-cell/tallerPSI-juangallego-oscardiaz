//CLASIFICACION DE EDADES
// 
import java.util.Scanner;

public class ejercicioNueve {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int niño = 0, adolescente = 0, adulto = 0, adultoMayor = 0;

        for (int i = 1; i <= 8; i++) {

            System.out.print("Ingrese edad: ");
            int edad = scanner.nextInt();

            if (edad <= 12) {
                niño++;
            } else if (edad <= 17) {
                adolescente++;
            } else if (edad <= 59) {
                adulto++;
            } else {
                adultoMayor++;
            }
        }

        System.out.println("Niños: " + niño);
        System.out.println("Adolescentes: " + adolescente);
        System.out.println("Adultos: " + adulto);
        System.out.println("Adultos mayores: " + adultoMayor);
    }
}