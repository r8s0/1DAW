package hojaEjercicios_arrays;

import java.util.Arrays;

public class E14_sinRepetidos {
    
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
    */
    
    static int[] sinRepetidos(int t[]){

        int[] sinCopias = new int[0];
        
        for (int i = 0; i < t.length; i++){
            
            if(!estaEn(sinCopias, t[i])){
                sinCopias = Arrays.copyOf(sinCopias, sinCopias.length + 1);
                sinCopias[sinCopias.length - 1] = t[i];
            }
            
        }
        Arrays.sort(sinCopias);
        return sinCopias;
    
    }
    
    static boolean estaEn(int t[], int elemento){
        
        for(int i = 0; i < t.length; i++){
            
            if (t[i] == elemento){
                return true;
            }
            
        }
        return false;
    
    }
    
    public static void main(String[] args) {
        
        int[] t = {1, 7, 2, 3, 2, 7, 0, 7, 1, 3, 4, 2, 3, 5};
        
        System.out.println("Array original: " + Arrays.toString(t));
        System.out.println("Array ordenado sin numeros duplicados: " + Arrays.toString(sinRepetidos(t)));
    
    }
}