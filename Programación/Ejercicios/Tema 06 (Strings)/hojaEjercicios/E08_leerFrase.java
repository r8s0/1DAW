package hojaEjercicios;

import java.util.InputMismatchException;
import java.util.Scanner;

public class E08_leerFrase {
    
    /* (Nivel 2) Escribe un programa en Java que haga lo siguiente:
            o Solicite al usuario que introduzca una frase completa por teclado.
            o Extraiga y muestre:
                ▪ a) Desde una posición específica ingresada por el usuario, el resto de la frase.
                ▪ b) Un segmento de la frase desde una posición inicial a una posición final, ambas
                definidas por el usuario.
        
    Hay que verificar si las posiciones introducidas por el usuario están dentro del rango válido de la
    frase. Si las posiciones están fuera del rango válido, el programa debe mostrar un mensaje de error
    e invitar al usuario a ingresarlas nuevamente.

    Se deben implementar los siguientes métodos:
        ● public static String leerFrase(Scanner sc): solicita al usuario una frase, la lee y la devuelve.
        ● public static int leerPosicionSimple(Scanner sc, int longitud, String mensaje): donde
        longitud es el tamaño de la frase que se ha leído previamente, y mensaje es el texto que se
        mostrará por pantalla solicitando al usuario que introduzca una posición. Comprueba que
        esté dentro de los límites (entre 0 y longitud-1), y devuelve una posición válida.
        ● public static int[] leerRango(Scanner sc, int longitud): donde longitud es el tamaño de la
        frase que se ha leído previamente. Solicita las posiciones inicial y final de un segmento de la
        cadena, comprueba que el rango sea válido (es decir que tanto la posición inicial como la
        final estén comprendidas entre 0 y longitud -1, y que la inicial sea menor o igual que l fina),
        y devuelve ambas posiciones en un array de enteros.
        ● public static void mostrarRestoFrase(String frase, int inicio): extrae y muestra el resto de la
        frase a partir de la posición indicada en inicio.
        ● public static void mostrarSegmento(String frase, int inicio, int fin): extrae y muestra el
        fragmento de la frase comprendido entre los valores de las posiciones inicio y fin.
        ● public static void main(String[] args): coordina la ejecución, llamando a los métodos
        auxiliares, y abre y cierra el objeto Scanner.
    */
    
    public static String leerFrase(Scanner sc){
        System.out.print("Introduce una frase completa: ");
        String frase = sc.nextLine();
        return frase;
    }
    
    public static int leerPosicionSimple(Scanner sc, int longitud, String mensaje){
        
        boolean valido = false;
        int posicion = 0;
        
        while (!valido){
            
            try{
                
                System.out.print(mensaje);
                posicion = sc.nextInt();
                
                if(posicion > longitud){
                    System.out.println("Error. La posicion deseada es mayor a la longitud. Pruebe de nuevo.");
                }
                else if (posicion < 0){
                    System.out.println("Error. La posicion deseada debe ser mayor o igual que 0. Pruebe de nuevo.");
                }
                else{
                    valido = true;
                }
                
            } catch(InputMismatchException e){
                System.out.println("Error. Solo se admiten numeros enteros mayores o iguales que 0. Pruebe de nuevo.");
            }
            
        }
        return posicion;
        
    }
    
    public static int[] leerRango(Scanner sc, int longitud){
        
        boolean valido = false;
        int posicionInicial = 0;
        int posicionFinal = 0;
        int[] posiciones = new int[2];
        
        while (!valido){
            
            try{
                
                System.out.print("Introduce la posicion inicial de un segmento de la cadena: ");
                posicionInicial = sc.nextInt();
                
                if(posicionInicial > longitud){
                    System.out.println("Error. La posicion inicial deseada es mayor a la longitud. Pruebe de nuevo.");
                }
                else if (posicionInicial < 0){
                    System.out.println("Error. La posicion inicial deseada debe ser mayor o igual que 0. Pruebe de nuevo.");
                }
                else{
                    valido = true;
                }
                
            } catch(InputMismatchException e){
                System.out.println("Error. Solo se admiten numeros enteros mayores o iguales que 0. Pruebe de nuevo.");
            }
            
        }
        
        valido = false;
        while (!valido){
            
            try{
                
                System.out.print("Introduce la posicion final de un segmento de la cadena: ");
                posicionFinal = sc.nextInt();
                
                if(posicionFinal > longitud){
                    System.out.println("Error. La posicion final deseada es mayor a la longitud. Pruebe de nuevo.");
                }
                else if (posicionFinal < posicionInicial){
                    System.out.println("Error. La posicion final deseada debe ser mayor que la posicion inicial. Pruebe de nuevo.");
                }
                else{
                    
                    valido = true;
                }
                
            } catch(InputMismatchException e){
                System.out.println("Error. Solo se admiten numeros enteros mayores o iguales que 0. Pruebe de nuevo.");
            }
            
        }
        posiciones[0] = posicionInicial;
        posiciones[1] = posicionFinal;
        return posiciones;
        
    }
    
    public static void mostrarRestoFrase(String frase, int inicio){
        System.out.println("Resto de la frase desde " + inicio + ": \"" + frase.substring((inicio - 1)) + "\"");
    }
    
    public static void mostrarSegmento(String frase, int inicio, int fin){
        System.out.println("Segmento de la frase desde " + inicio + " hasta " + fin + ": \"" + frase.substring((inicio - 1), fin) + "\""); // A inicio se le resta 1 porque las posiciones del string empiezan en 0, por lo que si el usuario quiere desde la posición 3, se empezaría desde una letra más alante (la 4).
    }
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        // Asignación de la frase a leer y de su longitud.
        String frase = leerFrase(sc);
        System.out.println("");
        int longitud = frase.length();
        
        // Creación desde donde se quiere imprimir el resto del array.
        int posicionSimple = leerPosicionSimple(sc, longitud, "Introduce una posicion: ");
        System.out.println("");
        
        // Creación de un segmento cualquiera del String.
        int[] posicionesSegmento = leerRango(sc, longitud);
        System.out.println("");
        
        // Resultados.
        mostrarRestoFrase(frase, posicionSimple);
        mostrarSegmento(frase, posicionesSegmento[0], posicionesSegmento[1]);
        
    }
    
}