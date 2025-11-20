package testproducto;

/**
 *
 * @author Leonardo Esparza Hernández v1.0 Fecha: 19/11/2025 Subclase
 * ProductoFresco herencia de la superclase Producto. Con su respectivo
 * constructor, métodos setters y getters y el método que permita mostrar la
 * información del objeto.
 */
public class ProductoFresco extends Producto {

    // Campos especificos de esta clase
    private String fechaEnvasado;
    private String paisOrigen;

    // Creación de nuestro constructor con siete argumentos
    public ProductoFresco(String clave, String nombreProducto, String fechaCaducidad, int numeroLote, double precioVenta,
            String fechaEnvasado, String paisOrigen) {

        // llamada explícita al constructor de la superclase Producto
        super(clave, nombreProducto, fechaCaducidad, numeroLote, precioVenta);
        
        // Inicializo los campos
        this.fechaEnvasado = fechaEnvasado;
        this.paisOrigen = paisOrigen;
    }

    /**
     * @return the fechaEnvasado 
     * Retorna la fecha en que fue envasado el producto
     */
    public String getFechaEnvasado() {
        return fechaEnvasado;
    }

    /**
     * @param fechaEnvasado the fechaEnvasado to set 
     * Método para establecer en que fecha fue envasado
     */
    public void setFechaEnvasado(String fechaEnvasado) {
        this.fechaEnvasado = fechaEnvasado;
    }

    /**
     * @return the paisOrigen
     * Retorna el país de origen del producto
     */
    public String getPaisOrigen() {
        return paisOrigen;
    }

    /**
     * @param paisOrigen the paisOrigen to set 
     * Método para establecer el país en que fue hecho el producto
     */
    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    // devuelve representación String del objeto ProductoFresco
    @Override
    public String toString() {
        return String.format(
                "%s: %s%n%s: %s%n%s: %s%n%s: %d%n%s: %.2f%n%s: %s%n%s: %s",
                "Clave del producto", getClave(),
                "Nombre del producto", getNombreProducto(),
                "Fecha de caducidad", getFechaCaducidad(),
                "Numero de lote", getNumeroLote(),
                "Precio de venta", getPrecioVenta(),
                "Fecha de envasado", fechaEnvasado,
                "Pais de origen", paisOrigen);
    }

}
