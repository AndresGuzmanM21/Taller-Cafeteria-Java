public class Ejercicio2 {

    public static void main(String[] args) {

        double subtotal = 42500.0;
        double porcentajeDescuento = 0.15;
        double limiteDescuento = 30000.0;

        boolean tieneDescuento = subtotal > limiteDescuento;

        double valorDescuento = tieneDescuento ? (subtotal * porcentajeDescuento) : 0.0;
        double totalPagar = subtotal - valorDescuento;

        System.out.printf("¿Tiene derecho al descuento?: %b%n", tieneDescuento);
        System.out.printf("Valor del descuento: $%.2f%n", valorDescuento);
        System.out.printf("Total a pagar: $%.2f%n", totalPagar);
    }
}
