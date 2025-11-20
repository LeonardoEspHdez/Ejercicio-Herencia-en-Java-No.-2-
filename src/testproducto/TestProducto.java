package testproducto;

/**
 *
 * @author Leonardo Esparza Hernández v1.0 Fecha: 19/11/2025 Main principal
 * Clase TestProducto donde se crea un objeto de cada una de las subclases
 * y se muestren los datos de cada uno de los objetos creados.
 */
public class TestProducto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Prueba de la superclase
        Producto miProducto =
                new Producto("7432938", "abc", "23/10/2025", 1, 2500);
        
        // Imprimiendo los datos de prueba de la superclase
        System.out.println("Prueba de la superclase:\n" + miProducto.toString());
        
        // Prueba de la subclase ProductoFresco
        ProductoFresco productoFresco = new ProductoFresco(
        "2839283", "Tilapia", "19/11/2025", 1, 180.23, "20/11/2025", "China");
        
        // Imprimiendo los datos del producto Fresco
        System.out.println("\nDatos del producto fresco:\n" + productoFresco.toString());
        
        // Prueba de la subclase ProductoRefrigerado
        ProductoRefrigerado productoRefrigerado = new ProductoRefrigerado(
        "4578102", "Camaron", "28/11/2025", 18, 200.50, "12F85");
        
        // Imprimiendo los datos del producto Fresco
        System.out.println("\nDatos del producto refrigerado:\n" + productoRefrigerado.toString());
        
        // Prueba de la subclase ProductoCongelado
        ProductoCongelado productoCongelado = new ProductoCongelado(
        "8922075", "Filete", "01/12/2025", 302, 190.10, -20);
        
        // Imprimiendo los datos del producto Congelado
        System.out.println("\nDatos del producto congelado:\n" + productoCongelado.toString());
    }
    
}
