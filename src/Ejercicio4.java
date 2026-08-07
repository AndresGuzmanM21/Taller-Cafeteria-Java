public class Ejercicio4 {
    public static void main(String[] args) {

        int inventarioCafe = 50;
        int consumoPorPedido = 2; // Cada pedido consume 2 unidades
        int numeroPedido = 1;

        while (inventarioCafe >= 10) {

            inventarioCafe = inventarioCafe - consumoPorPedido;

            System.out.println("Pedido " + numeroPedido);
            System.out.println("Inventario restante: " + inventarioCafe + " unidades");
            System.out.println();

            numeroPedido++;
        }

        System.out.println("El inventario bajó de 10 unidades.");
        System.out.println("Inventario final: " + inventarioCafe + " unidades.");
    }
}
