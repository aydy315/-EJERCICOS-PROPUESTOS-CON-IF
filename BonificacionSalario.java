import java.util.Scanner;
public class BonificacionSalario {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double salario;
        int anios;
        System.out.print("Ingrese el salario: ");
        salario = scanner.nextDouble();
        System.out.print("Ingrese los años de trabajo: ");
        anios = scanner.nextInt();
        if (anios > 5 && salario < 2000) {
            System.out.println("✅ Bono completo");
        } else if (anios > 5 || salario < 2000) {
            System.out.println("⚠️ Bono menor");
        } else {
            System.out.println("❌ Sin bono");
        }
        scanner.close();
    }
}