public class Ejercicio5 {
    public static void main(String[] args) {

        double montoApertura = -50; // Primer intento (inválido)
        int intento = 1;

        do {

            System.out.println("Intento " + intento);
            System.out.println("Monto ingresado: $" + montoApertura);

            if (montoApertura <= 0) {
                System.out.println("Monto inválido. Debe ser mayor a $0.\n");

                // Simulamos que el cajero vuelve a ingresar el monto
                montoApertura = 100000;
            }

            intento++;

        } while (montoApertura <= 0);

        System.out.println("Apertura de caja registrada correctamente.");
        System.out.println("Monto de apertura: $" + montoApertura);
    }
}
