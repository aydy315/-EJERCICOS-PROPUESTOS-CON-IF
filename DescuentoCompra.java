import java.util.Scanner;
public class DescuentoCompra {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double monto;
        String tipoCliente;
        double descuento = 0;
        double montoFinal;

        System.out.print("Ingrese el monto de la compra: ");
        monto = scanner.nextDouble();

        System.out.print("Ingrese tipo de cliente (VIP / NORMAL): ");
        tipoCliente = scanner.next();

        if (monto > 500 && tipoCliente.equalsIgnoreCase("VIP")) {
            descuento = 0.20;
        } else if (monto > 500) {
            descuento = 0.10;
        } else {
            descuento = 0.0;
        }

        montoFinal = monto - (monto * descuento);

        System.out.println("\n=== RESULTADO ===");
        System.out.println("Monto original: " + monto);
        System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
        System.out.println("Monto final: " + montoFinal);

        scanner.close();
    }
}
