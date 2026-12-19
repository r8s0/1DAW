package hojaEjercicios_arrays;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class E14_sinRepetidos_V3 {
    
    /* Implementar la siguiente función: 
    static int[] sinRepetidos(int[] t) 
    que devuelve una tabla como la recibida por parámetro pero eliminando
    totalmente de la tabla cualquier elemento que está repetido.
    Debe utilizar el método copyOf para ir construyendo el array sin los elementos repetidos.
    Ejemplo de ejecución:   
        tabla inicial: [1, 7, 2, 3, 2, 7, 0, 7, 1, 3, 4, 2, 3, 5]              
        tabla sin repetidos: [0, 4, 5]
    */
    
    /**
     * Función crearArray
     * Crea la tabla t con los números que introduzca el usuario.
     * @param sc - Es el escáner creado en main.
     * @return - Devuelve la tabla t creada.
     */
    static int[] crearArray(Scanner sc){
        
        boolean valido = false;
        int longitud = 0;
        
        while(!valido){
            
            try{
                System.out.print("Introduce la longitud del array: ");
                longitud = sc.nextInt();
                if (longitud < 0){
                    System.out.println("Introduce una longitud positiva. Prueba de nuevo.");
                }
                else{
                    valido = true;
                }
            } catch (InputMismatchException e){
                System.out.println("Error: introduce un numero. Prueba de nuevo.");
                sc.nextLine();
            }
            
        }
        
        // Creo la tabla t[] y le asigno la longitud deseada por el usuario.
        int[] t = new int[longitud];
        
        // For para llenar la tabla t[] a gusto del usuario.
        for(int i = 0; i < t.length; i++){
            
            valido = false;
            
            while(!valido){
                
                try{
                    System.out.print("Introduce el elemento " + (i + 1) + " del array: ");
                    t[i] = sc.nextInt();
                    valido = true;
                } catch (InputMismatchException e){
                    System.out.println("Error: introduce un numero. Prueba de nuevo.");
                    sc.nextLine();
                }
                
            }
              
        }   
        return t;
        
    }
    
    /**
     * Función repetido
     * Comprueba si un número está repetido más de una vez en una tabla.
     * @param t - Es la tabla principal creada por el usuario.
     * @param num - Es el número que se va a buscar si está repetido.
     * @return - Devuelve true si el número está repetido más de una vez en el array t[], false si no aparece más de una vez
     */
    static boolean repetido (int[] t, int num) {
        
        int cont=0; // Almacena el número de veces que aparece el elemento en la tabla

        // For para cuando encuentra 2 ocurrencias del mismo número
        for (int i = 0; i < t.length && cont <= 1; i++) {
            
            if (t[i] == num){
                cont++;
            }
            
        }
        return cont>1; // Si cont es mayor que 1 el elemento está repetido (aparece más de una vez)
        
    }
   
    /**
     * Función sinRepetidos
     * Crea la tabla sinrep[] y le añade los valores que aparecen una única vez en toda la tabla inicial.
     * @param t - Es la tabla principal creada por el usuario.
     * @return - Devuelve la tabla sinrep[] creada.
     */  
    static int[] sinRepetidos(int[] t) {
        
        int sinrep[] = new int[0]; 

        // For para recorrer la tabla t buscando cada numero de t(asignado como elemento).
        for (int elemento : t) {
            
            if (!repetido(t, elemento)) {
                sinrep = Arrays.copyOf(sinrep, sinrep.length + 1); // Añado un elemento a la tabla
                sinrep[sinrep.length - 1] = elemento; // Incluyo el valor en el último elemento de la tabla (el que acabo de añadir)
            }

        }
        return sinrep;
        
    }
 
    /**
     * Función main
     * Crea el escáner, llama a las funciones necesarias e imprime los resultados.
     * @param args 
     */
    public static void main(String[] args) {
        
        // Creo el escáner que voy a utilizar 
        Scanner sc = new Scanner(System.in);
        
        // Asigno las tablas
        int sin[], con[] = crearArray(sc);
        sin = sinRepetidos(con);
        
        // Imprimo los resultados
        System.out.println("Con:" + Arrays.toString(con));
        System.out.println("Sin:" + Arrays.toString(sin));
        
    }

}