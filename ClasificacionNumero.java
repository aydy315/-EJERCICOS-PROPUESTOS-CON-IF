import java.util.Scanner;
public class ClasificacionNumero {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int numero = scanner.nextInt();
        if (numero > 0) {
            System.out.println("El número es POSITIVO");
        } else if (numero < 0) {
            System.out.println("El número es NEGATIVO");
        } else {
            System.out.println("El número es CERO");
        }
        if (numero % 2 == 0) {
            System.out.println("El número es PAR");
        } else {
            System.out.println("El número es IMPAR");
        }

        scanner.close();
    }
}
