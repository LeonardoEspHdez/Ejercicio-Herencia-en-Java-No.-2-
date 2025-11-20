package testproducto;

/**
 *
 * @author Leonardo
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
    }
    
}
