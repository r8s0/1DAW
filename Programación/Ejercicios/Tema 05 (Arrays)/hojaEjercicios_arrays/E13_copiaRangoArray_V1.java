package hojaEjercicios_arrays;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class E13_copiaRangoArray_V1 {
    
    /* ENUNCIADO:
    Implementa en java el método static int[] copiaRangoArray (int aOrigen [], int desde, int hasta) que
    debe funcionar igual que el método copyOfRange de la clase Arrays.
    Nota: es muy importante validar los valores de los parámetros desde y hasta para no
    salirnos de los elementos del array.
    */
    
    /**
     * Función copiaRangoArray
     * Copia los elementos el arrayOrigen en otra tabla llamada "copia"
     * @param aOrigen - Es la tabla original.
     * @param desde - Es la posición desde la que se va a copiar la tabla original.
     * @param hasta - Es la posición hasta la que se va a copiar la tabla original.
     * @return - Devuelve la tabla copiada en la tabla "copia" o una tabla vacía si no hay números que copiar.
     */
    static int[] copiaRangoArray(int aOrigen[], int desde, int hasta){
        
        if(desde >= hasta || desde < 0 || hasta > aOrigen.length){
            int[] sinNadaQueCopiar = new int[0];
            return sinNadaQueCopiar;
        }
        else{
            int[] copia = new int [(hasta - desde)];

            for(int i = 0; i < (hasta - desde); i++){
                copia[i] = aOrigen[(desde + i)];
            }
            return copia;
        }

    }
    
    /**
     * Función main
     * Declara la tabla "aOrigen" y la tabla "copia", además de llamar a las funciones necesarias.
     * @param args 
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int[] aOrigen = {10, 15, 20, 25, -4, -8};
        int desdeNumACopiar = 0;
        int hastaNumACopiar = 0;
        boolean valido = false;
        
        do{
            
            try{
                System.out.print("Introduce desde que elemento deseas copiar: ");
                desdeNumACopiar = sc.nextInt();
                    
                System.out.print("Introduce hasta que elemento deseas copiar: ");
                hastaNumACopiar = sc.nextInt();
                
                if(desdeNumACopiar >= hastaNumACopiar || hastaNumACopiar > aOrigen.length || desdeNumACopiar < 0){
                    
                    if(desdeNumACopiar < 0){
                        System.out.println("Error: desde donde se quiere empezar a copiar debe ser mayor o igual que cero. Prueba de nuevo.");
                    }
                    else if(hastaNumACopiar > aOrigen.length){
                        System.out.println("Error: hasta donde se quiere acabar de copiar debe ser menor o igual a la longitud de la tabla. Prueba de nuevo.");
                    }
                    else if(desdeNumACopiar >= hastaNumACopiar){
                        System.out.println("Error: desde donde se quiere empezar a copiar debe ser menor que hasta donde se quiere acabar de copiar. Prueba de nuevo.");
                    }
                    
                }
                else{
                    valido = true;
                }
                
            } catch(InputMismatchException e){
                System.out.println("Error: introduce un numero entero. Prueba de nuevo.");
                sc.nextLine();
            }
                 
        }while(!valido);
        
        System.out.println("");
        
        System.out.println("El array original es: " + Arrays.toString(aOrigen));
        
        int[] copia = copiaRangoArray(aOrigen, desdeNumACopiar, hastaNumACopiar);
        System.out.println("El array copiado es: " + Arrays.toString(copia));
        
    }
    
}