import java.util.Scanner;

public class ConversorMonedas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] monedas = {"PEN", "USD", "EUR", "JPY", "MXN", "BOB", "ARS", "PYG", "CLP", "COP", "BRL", "GBP", "RUB"};
        String[] nombres = {"Sol peruano", "Dólar estadounidense", "Euro", "Yen japonés", "Peso mexicano", "Boliviano",
                "Peso argentino", "Guaraní paraguayo", "Peso chileno", "Peso colombiano", "Real brasileño",
                "Libra esterlina", "Rublo ruso"};
        double[] tasas = {1, 0.27, 0.25, 36.0, 5.0, 1.92, 49.0, 2000.0, 220.0, 1150.0, 1.45, 0.22, 20.0};
        String[] simbolos = {"S/", "$", "€", "¥", "$", "Bs.", "$", "Gs.", "$", "$", "R$", "£", "₽"};

        boolean continuar = true;

        while (continuar) {
            System.out.print("\nIngresa la cantidad de dinero: ");
            double cantidad = scanner.nextDouble();
            if (cantidad <= 0) {
                System.out.println("Cantidad inválida.");
                continue;
            }

            System.out.println("Monedas disponibles:");
            for (int i = 0; i < monedas.length; i++) {
                System.out.println((i + 1) + ". " + monedas[i] + " - " + nombres[i]);
            }

            System.out.print("Selecciona el número de la moneda de origen: ");
            int origenIndex = scanner.nextInt() - 1;
            if (origenIndex < 0 || origenIndex >= monedas.length) {
                System.out.println("Selección inválida.");
                continue;
            }

            System.out.print("Selecciona el número de la moneda destino: ");
            int destinoIndex = scanner.nextInt() - 1;
            if (destinoIndex < 0 || destinoIndex >= monedas.length) {
                System.out.println("Selección inválida.");
                continue;
            }

            double cantidadEnPen = cantidad / tasas[origenIndex];
            double resultado = cantidadEnPen * tasas[destinoIndex];

            System.out.println("\nSon " + simbolos[origenIndex] + String.format("%.2f", cantidad) + " " + monedas[origenIndex] +
                    " (" + nombres[origenIndex] + ") a " + simbolos[destinoIndex] + String.format("%.2f", resultado) + " " +
                    monedas[destinoIndex] + " (" + nombres[destinoIndex] + ")");

            System.out.print("\n¿Deseas hacer otra conversión? (s/n): ");
            String respuesta = scanner.next();
            if (!respuesta.equalsIgnoreCase("s")) {
                continuar = false;
                System.out.println("¡Gracias por usar el conversor de monedas consultas al email riesgo21@gmail.com !");
            }
        }
    }
}
