import java.util.Scanner;
public class EvaluacionTriangulo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double lado1, lado2, lado3;
        System.out.print("Ingrese el lado 1: ");
        lado1 = scanner.nextDouble();
        System.out.print("Ingrese el lado 2: ");
        lado2 = scanner.nextDouble();
        System.out.print("Ingrese el lado 3: ");
        lado3 = scanner.nextDouble();
        if (lado1 + lado2 > lado3 &&
            lado1 + lado3 > lado2 &&
            lado2 + lado3 > lado1) {
            System.out.println("\n✅ Sí forman un triángulo");
            if (lado1 == lado2 && lado2 == lado3) {
                System.out.println("🔺 Triángulo equilátero");
            } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
                System.out.println("🔺 Triángulo isósceles");
            } else {
                System.out.println("🔺 Triángulo escaleno");
            }
        } else {
            System.out.println("\n❌ No forman un triángulo");
        }
        scanner.close();
    }
}
