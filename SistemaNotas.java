import java.util.Scanner;
public class SistemaNotas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double nota1, nota2, nota3;
        double promedio;
        System.out.print("Ingrese la nota 1: ");
        nota1 = scanner.nextDouble();
        System.out.print("Ingrese la nota 2: ");
        nota2 = scanner.nextDouble();
        System.out.print("Ingrese la nota 3: ");
        nota3 = scanner.nextDouble();
        promedio = (nota1 + nota2 + nota3) / 3;
        System.out.println("\nPromedio: " + promedio);
        if (promedio >= 11) {
            System.out.println("✅ Aprobado");
        } else if (promedio > 8) {
            System.out.println("⚠️ Recuperación");
        } else {
            System.out.println("❌ Desaprobado");
        }
        scanner.close();
    }
}
