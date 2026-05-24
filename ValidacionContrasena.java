import java.util.Scanner;
public class ValidacionContrasena {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int contrasena;
        System.out.print("Ingrese una contraseña (número): ");
        contrasena = scanner.nextInt();
        if (contrasena > 1000 && contrasena < 9999) {
            System.out.println("✅ Contraseña válida");
        } else {
            System.out.println("❌ Contraseña inválida");
        }
        scanner.close();
    }
}