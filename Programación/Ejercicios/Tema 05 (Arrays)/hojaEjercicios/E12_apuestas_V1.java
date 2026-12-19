package hojaEjercicios_arrays;
import java.util.Arrays;

public class E12_apuestas_V1 {
   
    /* ENUNCIADO:
    -- Definir una función que tome como parámetros dos tablas, la primera 
    con los 6 números de una apuesta de la primitiva, y la segunda (ordenada) 
    con los 6 núrneros de la combina ción ganadora. La función devolverá el 
    número de aciertos. 
    -- La Lotería Primitiva es un juego de azar que consiste en elegir 6 números diferentes entre 1 y 49,
    con el objetivo de acertar la combinación ganadora en el sorteo correspondiente. Notas:
        ·Puedes utilizar los métodos que necesites de la clase Arrays, excepto los que realizan copia
    de arrays
    -- V1: los valores de la apuesta y de la combinación 
    ganadora se escriben en el programa en orden ascendente. Usa el método de 
    búsqueda binaria de la clase Arrays.
    */
    
    /**
     * Funcion numAciertos
     * Cuenta la cantidad de numeros acertados
     * @param apuesta - Es la tabla donde se almacena la apuesta del jugador.
     * @param combGanadora - Es la tabla donde se almacena la apuesta ganadora.
     * @return - Devuelve la cantidad de numeros acertados
     */
    static int numAciertos (int[] apuesta, int[] combGanadora){
        int aciertos = 0;
        
        for(int i = 0; i < apuesta.length; i++){
            
            if(Arrays.binarySearch(combGanadora, apuesta[i]) >= 0){
                aciertos++;
            }
            
        }
        
        return aciertos;
    }
    
    /**
     * Funcion main
     * Declara la tabla "apuesta" y la tabla "combGanadora", además de llamar a las funciones necesarias.
     * @param args 
     */
    public static void main(String[] args) {
        
        int[] apuesta = {6, 10, 17, 21, 28, 33};
        int[] combGanadora = {5, 11, 18, 22, 29, 34};
        
        System.out.println("");
        System.out.println("Apuesta: " + Arrays.toString(apuesta));
        
        System.out.println("La combinacion ganadora: " + Arrays.toString(combGanadora));
        System.out.println("");
        
        int aciertos = numAciertos(apuesta, combGanadora);
        System.out.println("Has acertado " + aciertos + " numeros.");
    }
    
}