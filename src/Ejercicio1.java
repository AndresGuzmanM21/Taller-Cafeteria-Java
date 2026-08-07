public class Ejercicio1 {
    public static void main(String[] args) {

        String nombreProducto = "Capuchino Vainilla";
        double precioUnitario = 4500.50;
        int cantidadInventario = 15;
        boolean disponibleHoy = true;
        char codigoProducto = 'C';


        System.out.println(String.format("Producto: %s", nombreProducto));
        System.out.println(String.format("Precio: $%.2f", precioUnitario));
        System.out.println(String.format("Inventario: %d unidades", cantidadInventario));
        System.out.println(String.format("¿Disponible hoy?: %b", disponibleHoy));
        System.out.println(String.format("Código: %c", codigoProducto));
    }
}


