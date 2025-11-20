package testproducto;

/**
 * @author Leonardo Esparza Hernández v1.0 Fecha: 19/11/2025 Subclase
 * ProductoRefrigerado herencia de la superclase Producto. Con su respectivo
 * constructor, métodos setters y getters y el método que permita mostrar la
 * información del objeto.
 */
public class ProductoRefrigerado extends Producto {

    // Campos especificos de esta clase
    private String codigoOrganismo;

    // Creación de nuestro constructor con seis argumentos
    public ProductoRefrigerado(String clave, String nombreProducto, String fechaCaducidad, int numeroLote, double precioVenta,
            String codigoOrganismo) {

        // llamada explícita al constructor de la superclase Producto
        super(clave, nombreProducto, fechaCaducidad, numeroLote, precioVenta);

        this.codigoOrganismo = codigoOrganismo;
    }

    /**
     * @return the codigoOrganismo 
     * Retorna el código del organismo de supervisión alimentaria
     */
    public String getCodigoOrganismo() {
        return codigoOrganismo;
    }

    /**
     * @param codigoOrganismo the codigoOrganismo to set 
     * Permite establecer el código del organismo de supervisión alimentaria
     */
    public void setCodigoOrganismo(String codigoOrganismo) {
        this.codigoOrganismo = codigoOrganismo;
    }

    // devuelve representación String del objeto ProductoRefrigerado
    @Override
    public String toString() {
        return String.format(
                "%s: %s%n%s: %s%n%s: %s%n%s: %d%n%s: %.2f%n%s: %s",
                "Clave del producto", getClave(),
                "Nombre del producto", getNombreProducto(),
                "Fecha de caducidad", getFechaCaducidad(),
                "Numero de lote", getNumeroLote(),
                "Precio de venta", getPrecioVenta(),
                "Codigo del organismo", codigoOrganismo);
    }

}
