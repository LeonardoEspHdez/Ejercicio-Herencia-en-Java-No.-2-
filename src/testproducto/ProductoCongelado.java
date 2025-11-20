package testproducto;

/**
 * @author Leonardo Esparza Hernández v1.0 Fecha: 19/11/2025 Subclase
 * ProductoCongelado herencia de la superclase Producto. Con su respectivo
 * constructor, métodos setters y getters y el método que permita mostrar la
 * información del objeto.
 */
public class ProductoCongelado extends Producto {

    // Campo especifico de la clase
    private double temperaturaCongelacion;

    // Creación de nuestro constructor con seis argumentos
    public ProductoCongelado(String clave, String nombreProducto, String fechaCaducidad, int numeroLote, double precioVenta,
            double temperaturaCongelacion) {

        // llamada explícita al constructor de la superclase Producto
        super(clave, nombreProducto, fechaCaducidad, numeroLote, precioVenta);

        // Inicializamos el campo en el constructor con el mismo método
        setTemperaturaCongelacion(temperaturaCongelacion);
    }

    /**
     * @return the temperaturaCongelacion 
     * Retorna la temperatura recomendada de congelación
     */
    public double getTemperaturaCongelacion() {
        return temperaturaCongelacion;
    }

    /**
     * @param temperaturaCongelacion the temperaturaCongelacion to set
     * Con este método establecemos la temperatura recomendada de congelación y además
     * hacemos una verificación de si la temperatura ingresada es menor o igual
     * a 0.
     */
    public void setTemperaturaCongelacion(double temperaturaCongelacion) {
        // si precioVenta no es válida, lanza excepción
        if (temperaturaCongelacion > -18.00) {
            throw new IllegalArgumentException("La temperatura de congelacion recomendada debe ser <= -18.0");
        } else {
            this.temperaturaCongelacion = temperaturaCongelacion;
        }
    }

    // devuelve representación String del objeto ProductoCongelado
    @Override
    public String toString() {
        return String.format(
                "%s: %s%n%s: %s%n%s: %s%n%s: %d%n%s: %.2f%n%s: %.2f",
                "Clave del producto", getClave(),
                "Nombre del producto", getNombreProducto(),
                "Fecha de caducidad", getFechaCaducidad(),
                "Numero de lote", getNumeroLote(),
                "Precio de venta", getPrecioVenta(),
                "Temperatura recomendada de congelacion", temperaturaCongelacion);
    }

}
