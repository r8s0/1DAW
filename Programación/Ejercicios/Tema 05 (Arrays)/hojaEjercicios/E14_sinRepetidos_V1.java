package hojaEjercicios_arrays;
import java.util.Arrays;

public class E14_sinRepetidos_V1 {
    
    /* ENUNCIADO:
    Implementar la función: int[l sinRepetidos t ) , que construye y devuelve una
    tabla de la longitud apropiada, con los elementos de t, donde se han eliminado los da-
    tos repetidos.
    Nota: Para solucionar este ejercicio debes implementar la siguiente función:
    static int[] sinRepetidos(int[] t) y utilizar el método copyOf para ir construyendo 
    el array sin los elementos repetidos.
    Ejemplo de ejecución::
    tabla inicial: [1, 7, 2, 3, 2, 7, 0, 7, 1, 3, 4, 2, 3, 5]
    tabla sin repetidos: [0, 1, 2, 3, 4, 5, 7]
    V1: utilizar el método buscar del ejercicio 8 (actividad propuesta 5.4 del libro).
    */
    
    /**
     * Función sinRepetidos
     * Copia los valores de la tabla principal una sola vez sin duplicados en la tabla "sinCopias".
     * @param t - Es la tabla de los numeros principales.
     * @return - Devuelve la tabla "sinCopias" con los números de t sin duplicados.
     */
    static int[] sinRepetidos(int t[]){

        int[] sinCopias = new int[0];
        
        for (int i = 0; i < t.length; i++){
            
            if(buscar(sinCopias, t[i]) == -1){
                sinCopias = Arrays.copyOf(sinCopias, sinCopias.length + 1);
                sinCopias[sinCopias.length - 1] = t[i];
            }
            
        }
        Arrays.sort(sinCopias);
        return sinCopias;
    
    }
    
    /**
     * Funcion buscar
     * Busca la primera posición del valor clave en el array t.
     * @param t - Es la tabla de los numeros principales.
     * @param clave - Es el numero que se busca dentro de la tabla "t".
     * @return Devuelve la la posición donde se encuentra clave. Si no se encuentra ninguna posicion de ocurrencia se devolverá el valor -1.
     */
    static int buscar(int tabla[], int clave){
        
        for(int i = 0; i < tabla.length; i++){
            
            if (tabla[i] == clave){
                return i;
            }
            
        }
        return -1;
    
    }
    
    /**
     * Función main
     * Llama a las funciones necesarias e imprime las soluciones.
     * @param args 
     */
    public static void main(String[] args) {
        
        int[] t = {1, 7, 2, 3, 2, 7, 0, 7, 1, 3, 4, 2, 3, 5};
        
        System.out.println("Array original: " + Arrays.toString(t));
        System.out.println("Array ordenado sin numeros duplicados: " + Arrays.toString(sinRepetidos(t)));
    
    }
}