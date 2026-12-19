package actividadesResueltas;
import java.util.Arrays;
import java.util.Scanner;

public class act5_06_apuesta {
   
    static int numAciertos (int[] apuesta, int[] combGanadora){
        int aciertos = 0;
        
        for(int i = 0; i < apuesta.length; i++){
            
            for(int j = 0; j < combGanadora.length; j++)
            if(apuesta[i] == combGanadora[j]){
                aciertos++;
            }
        }
        
        return aciertos;
    }
    
    public static void main(String[] args) {
        
        /* Definir una función que tome como parámetros dos tablas, la primera 
           con los 6 números de una apuesta de la primitiva, y la segunda (ordenada) 
           con los 6 núrneros de la combina ción ganadora. La función devolverá el 
           número de aciertos. */
        
        Scanner sc = new Scanner(System.in);
        int[] apuesta = new int[6];
        int[] combGanadora = new int[6];
        
        for(int i = 0; i < apuesta.length; i++){
            System.out.print("Introduce el " + (i + 1) + " numero: ");
            apuesta[i] = sc.nextInt();
        }
        System.out.println("");
        System.out.println("Apuesta: " + Arrays.toString(apuesta)); // En este array, el usuario puede introducir numeros repetidos. No debería ocurrir en una apuesta de la primitiva.
        
        for(int i = 0; i < combGanadora.length; i++){
            combGanadora[i] = (int) ((Math.random() * 49) + 1);
        }
        Arrays.sort(combGanadora);
        System.out.println("La combinacion ganadora: " + Arrays.toString(combGanadora)); // En este array, pueden haber numeros repetidos dado que existe la probabilidad de que se repitan dos numeros. No debería ocurrir en una apuesta de la primitiva.
        System.out.println("");
        
        int aciertos = numAciertos(apuesta, combGanadora);
        System.out.println("Has acertado " + aciertos + " numeros.");
    }
    
}