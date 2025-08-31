public class Programa {
    public static void main(String[] args) {
        Neumatico n = new Neumatico("A1B2-205/55R16", 59990, "All-Season 16\"", 24, true);

        System.out.println(n.mostrarCodigoYTipo());
        System.out.println("Texto disponibilidad: " + n.mostrarDisponibilidad());
        System.out.println("¿Disponible (boolean)? " + n.estaDisponible());

        double precioFinal15 = n.precioConRecargo(15);
        System.out.println("Precio con 15% recargo: " + precioFinal15);

        double inventario = n.valorInventario();
        System.out.println("Valor de inventario (neto): " + inventario);
    }
}
