import java.util.Scanner;
public class SistemaAcceso {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String usuario;
        int contrasena;

        System.out.print("Ingrese usuario: ");
        usuario = scanner.next();

        System.out.print("Ingrese contraseña: ");
        contrasena = scanner.nextInt();

        if (usuario.equals("admin") && contrasena == 1234) {
            System.out.println("✅ Acceso correcto");
        } else {
            System.out.println("❌ Acceso denegado");
        }

        scanner.close();
    }
}
