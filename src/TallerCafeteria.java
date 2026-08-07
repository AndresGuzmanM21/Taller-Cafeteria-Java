public class TallerCafeteria {
    public static void main(String[] args) {

        // Menú
        String[] nombres = {
                "Café americano",
                "Capuchino",
                "Jugo naranja",
                "Tostada",
                "Brownie"
        };

        double[] precios = {
                3500,
                5000,
                4000,
                4500,
                6000
        };

        char[] categorias = {
                'B',
                'B',
                'F',
                'C',
                'P'
        };

        // Pedidos
        int[] pedidoProducto = {
                0,
                2,
                1,
                4,
                0,
                3
        };

        int[] pedidoCantidad = {
                2,
                1,
                3,
                1,
                1,
                2
        };

        // Inventario de Brownie
        int inventarioBrownie = 10;

        // Apertura de caja
        double aperturaCaja = -100;

        do {

            System.out.println("Intentando abrir la caja con: $" + aperturaCaja);

            if (aperturaCaja <= 0) {
                System.out.println("Monto inválido.");
                aperturaCaja = 50000;
            }

        } while (aperturaCaja <= 0);

        System.out.println("Caja abierta correctamente con $" + aperturaCaja);
        System.out.println();

        double totalRecaudado = 0;
        double mayorValor = 0;
        int pedidoMayor = 0;

        // Procesamiento de pedidos
        for (int i = 0; i < pedidoProducto.length; i++) {

            int producto = pedidoProducto[i];
            int cantidad = pedidoCantidad[i];

            System.out.println("-------------");
            System.out.println("Pedido #" + (i + 1));
            System.out.println("Producto: " + nombres[producto]);
            System.out.println("Cantidad: " + cantidad);

            switch (categorias[producto]) {

                case 'B':
                    System.out.println("Categoría: Bebida caliente");
                    break;

                case 'F':
                    System.out.println("Categoría: Bebida fría");
                    break;

                case 'C':
                    System.out.println("Categoría: Comida");
                    break;

                case 'P':
                    System.out.println("Categoría: Postre");
                    break;
            }

            // Validación de inventario del Brownie
            if (producto == 4) {

                if (cantidad > inventarioBrownie) {
                    System.out.println("Producto agotado. No hay suficiente inventario.");
                    continue;
                } else {
                    inventarioBrownie = inventarioBrownie - cantidad;
                }

            }

            double subtotal = cantidad * precios[producto];

            System.out.println("Subtotal: $" + subtotal);

            if (subtotal > 12000) {

                subtotal = subtotal - (subtotal * 0.10);

                System.out.println("Se aplicó descuento del 10%.");

            } else {

                System.out.println("No aplica descuento.");

            }

            System.out.println("Valor final: $" + subtotal);

            totalRecaudado = totalRecaudado + subtotal;

            if (subtotal > mayorValor) {

                mayorValor = subtotal;
                pedidoMayor = i + 1;

            }

        }

        System.out.println();
        System.out.println("========== REPORTE FINAL ==========");
        System.out.println("Total de pedidos procesados: " + pedidoProducto.length);
        System.out.println("Total recaudado: $" + totalRecaudado);
        System.out.println("Pedido con mayor valor: Pedido #" + pedidoMayor);
    }
}
