package hojaEjercicios_arrays;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class E09_copiaArray {
    
    /* ENUNCIADO:
    Implementa en java el método static int[] copiaArray (int[] arrayOrigen, 
    int numElemArray) que debe funcionar igual que el método copyOf de la 
    clase Arrays.
    */
    
    /**
     * Función copiaArray
     * Copia el arrayOrigen en otra tabla llamada "copia"
     * @param arrayOrigen - Es la tabla donde se almacena el array principal.
     * @param numElemArray - Es un número entero mayor que cero que almacena cuantos elementos se desean copiar.
     * @return - Devuelve la tabla principal copiada en la tabla "copia"
     */
    static int[] copiaArray (int[] arrayOrigen, int numElemArray){
        int[] copia = new int [numElemArray];

        for(int i = 0; i < arrayOrigen.length && i < numElemArray; i++){
            copia[i] = arrayOrigen[i];
        }
        return copia;
    }
    
    /**
     * Función main
     * Declara la tabla "arrayOrigen" y la tabla "copia", además de llamar a las funciones necesarias.
     * @param args 
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int numElemArray = 0;
        boolean valido = false;
        
        do{
            while(!valido){
                
                try{
                    System.out.print("Introduce cuantos elementos deseas copiar: ");
                    numElemArray = sc.nextInt();
                    if(numElemArray > 0){
                        valido = true;
                    }
                    else{
                        System.out.println("Error: introduce un numero mayor que cero.");
                    }
                } catch(InputMismatchException e){
                    System.out.println("Error: introduce un numero positivo mayor que cero. ");
                    sc.nextLine();
                }
                
            }
            
        }while(numElemArray <= 0);
        
        System.out.println("");

        int[] arrayOrigen = {10, 15, 20, 25, -4, -8};
        
        System.out.println("El array original es: " + Arrays.toString(arrayOrigen));
        
        int[] copia = copiaArray(arrayOrigen, numElemArray);
        System.out.println("El array copiado es: " + Arrays.toString(copia));
        
    }
    
}