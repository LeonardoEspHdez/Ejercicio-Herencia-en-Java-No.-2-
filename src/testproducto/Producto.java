package testproducto;

/**
 *
 * @author Leonardo
 */
public class Producto {

    private String clave;
    private String nombreProducto;
    private String fechaCaducidad;
    private int numeroLote;
    private double precioVenta;

    public Producto(String clave, String nombreProducto, String fechaCaducidad, int numeroLote, double precioVenta) {
        this.clave = clave;
        this.nombreProducto = nombreProducto;
        this.fechaCaducidad = fechaCaducidad;
        this.numeroLote = numeroLote;
        setPrecioVenta(precioVenta);

    }

    /**
     * @return the clave
     */
    public String getClave() {
        return clave;
    }

    /**
     * @param clave the clave to set
     */
    public void setClave(String clave) {
        this.clave = clave;
    }

    /**
     * @return the nombreProducto
     */
    public String getNombreProducto() {
        return nombreProducto;
    }

    /**
     * @param nombreProducto the nombreProducto to set
     */
    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    /**
     * @return the fechaCaducidad
     */
    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    /**
     * @param fechaCaducidad the fechaCaducidad to set
     */
    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    /**
     * @return the numeroLote
     */
    public int getNumeroLote() {
        return numeroLote;
    }

    /**
     * @param numeroLote the numeroLote to set
     */
    public void setNumeroLote(int numeroLote) {
        this.numeroLote = numeroLote;
    }

    /**
     * @return the precioVenta
     */
    public double getPrecioVenta() {
        return precioVenta;
    }

    /**
     * @param precioVenta the precioVenta to set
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
