package pruebas;

public class Ejemplo05_MayusculaPrimeraLetra {
    
    /* EJEMPLO 5: Primera letra en mayúscula */
    
    public static void main(String[] args) {
        
        String nombre = "rodrigo";
        System.out.println("Nombre inicial: " + nombre);
        
        String primera = nombre.substring(0,1).toUpperCase(); // Cogemos la primera letra del string y la hacemos mayúscula.
        String resto = nombre.substring(1).toLowerCase(); // Cogemos desde la posición 1 del string y las convertimos en minúsculas.
        
        System.out.println("Nombre capitalizado: " + primera + resto);
    
    }
    
}