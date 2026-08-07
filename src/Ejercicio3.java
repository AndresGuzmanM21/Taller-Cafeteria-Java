public class Ejercicio3 {
    public static void main(String[] args) {

        char codigoCategoria = 'B';
        String descripcion;
        int porcentajeIva;

        switch (codigoCategoria) {
            case 'B':
                descripcion = "Bebida caliente";
                porcentajeIva = 0;
                break;
            case 'F':
                descripcion = "Bebida fría";
                porcentajeIva = 5;
                break;
            case 'C':
                descripcion = "Comida";
                porcentajeIva = 8;
                break;
            case 'P':
                descripcion = "Postre";
                porcentajeIva = 8;
                break;
            default:
                descripcion = "Categoría no reconocida";
                porcentajeIva = -1;
                break;
        }

        if (porcentajeIva != -1) {
            System.out.printf("Categoría: %s (Código: %c)%n", descripcion, codigoCategoria);
            System.out.printf("IVA aplicable: %d%%%n", porcentajeIva);
        } else {
            System.out.println("Error: " + descripcion);
        }
    }

}

