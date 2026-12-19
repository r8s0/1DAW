package hojaEjercicios_arrays;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class E12_apuestas_V5 {
   
    /* ENUNCIADO:
    -- Definir una función que tome como parámetros dos tablas, la primera 
    con los 6 números de una apuesta de la primitiva, y la segunda (ordenada) 
    con los 6 núrneros de la combinación ganadora. La función devolverá el 
    número de aciertos. 
    -- La Lotería Primitiva es un juego de azar que consiste en elegir 6 números diferentes entre 1 y 49,
    con el objetivo de acertar la combinación ganadora en el sorteo correspondiente. Notas:
        ·Puedes utilizar los métodos que necesites de la clase Arrays, excepto los que realizan copia
        de arrays
    -- V5: Debes controlar que los valores sean correctos (números entre 1 y 49) y que no hay
    valores repetidos en ninguno de los arrays.
    */
    
    /**
     * Función numAciertos
     * Cuenta la cantidad de numeros acertados.
     * @param apuesta - Es la tabla donde se almacena la apuesta del jugador.
     * @param combGanadora - Es la tabla donde se almacena la apuesta ganadora.
     * @return - Devuelve la cantidad de numeros acertados.
     */
    static int numAciertos (int[] apuesta, int[] combGanadora){
        
        int aciertos = 0;
        
        for(int i = 0; i < apuesta.length; i++){
            
            for(int j = 0; j < combGanadora.length; j++){
                
                if (apuesta[i] == combGanadora[j]){
                    aciertos++;
                }
                
            }
            
        }
        return aciertos;
        
    }
    
    /**
     * Función estaEn
     * Busca si el numero generado o introducido está ya repetido.
     * @param tablaAComprobar - Es el lugar donde se almacena la tabla a comprobar, tanto la apuesta del jugador como la combinación ganadora.
     * @param num - Es el número generado/introducido.
     * @param hasta - Es el parámetro hasta el que busca la función.
     * @return - Devuelve "true" si está repetido o "false" si no lo está.
     */
    static boolean estaEn(int[] tablaAComprobar, int num, int hasta){
        
        for(int i = 0; i < hasta; i++){
            
            if(tablaAComprobar[i] == num){
                return true;
            }
            
        }
        return false;
        
    }
    
    /**
     * Función main
     * Declara la tabla "apuesta" y la tabla "combGanadora", además de llamar a las funciones necesarias para leer las tablas e imprimir el número de aciertos.
     * @param args 
     */
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        int numElemArray = 0;
        
        do{
            
            try{
                
                System.out.print("Introduce cuantos elementos deseas que tenga el array: ");
                numElemArray = sc.nextInt();
                
                if (numElemArray <= 0 || numElemArray >= 50){
                    System.out.println("Error: introduce un numero mayor que cero y menor que cincuenta.");
                }
                
            }catch(InputMismatchException e){
                
                System.out.println("Error: introduce un numero mayor que cero y menor que cincuenta.");
                sc.nextLine();
                
            }
            
        }while(numElemArray <= 0 || numElemArray >= 50);
        
        System.out.println("");
        
        int[] apuesta = new int[numElemArray];
        int num = 0;
        boolean valido = false;
        
        for(int i = 0; i < apuesta.length; i++){
            
            do{
                
                try{
                    
                    System.out.print("Introduce el elemento " + (i + 1) + " de la tabla: ");
                    num = sc.nextInt();
                    
                    if (num <= 49 && num >= 1 && !estaEn(apuesta, num, i)){
                        valido = true;
                    }
                    else{
                        
                        if(num > 49 || num < 1){
                            System.out.println("Error: el elemento debe estar comprendido entre 1 y 49. Prueba de nuevo");
                        }
                        else if(estaEn(apuesta, num, i)){
                            System.out.println("Error: el elemento no debe estar repetido. Prueba de nuevo.");
                        }
                        
                    }
                    
                } catch(InputMismatchException e){
                    
                    System.out.println("Error: introduce un numero entero. Prueba de nuevo. ");
                    sc.nextLine();
                    
                }
                
            }while(!valido);
            
            valido = false;
            apuesta[i] = num;
            
        }
        System.out.println("");
        
        int[] combGanadora = new int[numElemArray];
        
        for (int i = 0; i < combGanadora.length; i++){
            
            combGanadora[i] = (int) ((Math.random() * 49) + 1);
            
            while(estaEn(combGanadora, combGanadora[i], i)){
                combGanadora[i] = (int) ((Math.random() * 49) + 1);
            }
            
        }    

        Arrays.sort(combGanadora);
        
        System.out.println("");
        System.out.println("Apuesta: " + Arrays.toString(apuesta));
        
        System.out.println("La combinacion ganadora: " + Arrays.toString(combGanadora));
        System.out.println("");
        
        int aciertos = numAciertos(apuesta, combGanadora);
        System.out.println("Has acertado " + aciertos + " numeros.");
        
    }
    
}