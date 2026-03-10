//validacion contraseña
// 
import java.util.Scanner;

public class ejercicioOcho {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String clave = "java123";
        int intentos = 0;

        while (intentos < 3) {

            System.out.print("Ingrese contraseña: ");
            String ingreso = scanner.nextLine();

            if (ingreso.equals(clave)) {
                System.out.println("Acceso concedido");
                return;
            } else {
                System.out.println("Contraseña incorrecta");
            }

            intentos++;
        }

        System.out.println("Cuenta bloqueada");
    }
}
