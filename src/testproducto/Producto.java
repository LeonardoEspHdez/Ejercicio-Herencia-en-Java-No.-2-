package testproducto;

/**
 *
 * @author Leonardo Esparza Hernández v1.0 Fecha: 19/11/2025 Superclase con 
 * el constructor que recibe todos los parámetros y sólo valida el
 * dato de entrada del precio, el cual debe ser mayor que 0.
 * Así como todos los métodos setters y getters de los campos.
 */
public class Producto {

    // Creación de los campos que tienen en común los objetos de las tres subclases
    private String clave;
    private String nombreProducto;
    private String fechaCaducidad;
    private int numeroLote;
    private double precioVenta;

    // Constructor que recibe todos los parámetros y los inicializa
    public Producto(String clave, String nombreProducto, String fechaCaducidad, int numeroLote, double precioVenta) {
        this.clave = clave;
        this.nombreProducto = nombreProducto;
        this.fechaCaducidad = fechaCaducidad;
        this.numeroLote = numeroLote;
        setPrecioVenta(precioVenta);

    }

    /**
     * @return the clave
     * Retorna la clave del producto
     */
    public String getClave() {
        return clave;
    }

    /**
     * @param clave the clave to set
     * Establece la clave del producto
     */
    public void setClave(String clave) {
        this.clave = clave;
    }

    /**
     * @return the nombreProducto
     * Retorna el nombre del producto
     */
    public String getNombreProducto() {
        return nombreProducto;
    }

    /**
     * @param nombreProducto the nombreProducto to set
     * Establece el nombre del producto
     */
    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    /**
     * @return the fechaCaducidad
     * Retorna la fecha de caducidad del producto
     */
    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    /**
     * @param fechaCaducidad the fechaCaducidad to set
     * Establece la fecha de caducidad del producto
     */
    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    /**
     * @return the numeroLote
     * Retorna el número de lote del producto
     */
    public int getNumeroLote() {
        return numeroLote;
    }

    /**
     * @param numeroLote the numeroLote to set
     * Establece el número de lote del producto
     */
    public void setNumeroLote(int numeroLote) {
        this.numeroLote = numeroLote;
    }

    /**
     * @return the precioVenta
     * Retorna el precio de venta del producto
     */
    public double getPrecioVenta() {
        return precioVenta;
    }

    /**
     * @param precioVenta the precioVenta to set
     * Establece el precio de venta del producto
     */
    public void setPrecioVenta(double precioVenta) {
        // si precioVenta no es válida, lanza excepción
        if (precioVenta < 0.0) {
            throw new IllegalArgumentException("El precio de venta debe ser >= 0.0");
        } else {
            this.precioVenta = precioVenta;
        }
    }

    // devuelve representación String del objeto Producto
    @Override
    public String toString() {
        return String.format(
                "%s: %s%n%s: %s%n%s: %s%n%s: %d%n%s: %.2f",
                "Clave del producto", clave,
                "Nombre del producto", nombreProducto,
                "Fecha de caducidad", fechaCaducidad,
                "Numero de lote", numeroLote,
                "Precio de venta", precioVenta);
    }

}
