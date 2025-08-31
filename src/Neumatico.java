public class Neumatico {                               // Clase pública

    // ----- Atributos -----
    private String codigo;                             // Identificador alfanumérico
    private double precio;                             // Precio base/neto
    private String tipo;                               // Descripción del neumático
    private int unidadesEnStock;                       // Stock disponible
    private boolean disponibilidad;                    // true si se puede vender

    // ----- Constructor -----
    public Neumatico(String codigo, double precio, String tipo,
                      int unidadesEnStock, boolean disponibilidad) {
        if (codigo == null || codigo.isBlank())
            throw new IllegalArgumentException("codigo vacío");
        if (precio < 0)
            throw new IllegalArgumentException("precio negativo");
        if (tipo == null || tipo.isBlank())
            throw new IllegalArgumentException("tipo vacío");
        if (unidadesEnStock < 0)
            throw new IllegalArgumentException("unidades negativas");

        this.codigo = codigo;
        this.precio = precio;
        this.tipo = tipo;
        this.unidadesEnStock = unidadesEnStock;
        this.disponibilidad = disponibilidad;
    }

    // ----- Métodos -----

    // Calcula el precio final aplicando un recargo porcentual (ej. 15 -> +15%)
    public double precioConRecargo(double porcentaje) {
        return precio * (1 + porcentaje / 100.0);
    }

    // Devuelve "Código: <...> | Tipo: <...>"
    public String mostrarCodigoYTipo() {
        return "Código: " + codigo + " | Tipo: " + tipo;
    }

    // Valor de inventario = unidades * precio base
    public double valorInventario() {
        return unidadesEnStock * precio;
    }

    // Devuelve true/false según disponibilidad
    public boolean estaDisponible() {
        return disponibilidad;
    }

    // Devuelve "Disponible" o "No disponible"
    public String mostrarDisponibilidad() {
        return disponibilidad ? "Disponible" : "No disponible";
    }

    // ----- Getters opcionales -----
    public String getCodigo() { return codigo; }
    public double getPrecio() { return precio; }
    public String getTipo() { return tipo; }
    public int getUnidadesEnStock() { return unidadesEnStock; }
}
