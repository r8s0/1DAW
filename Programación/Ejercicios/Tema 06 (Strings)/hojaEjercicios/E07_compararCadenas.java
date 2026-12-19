package hojaEjercicios;
import java.util.Scanner;

public class E07_compararCadenas {
    
    /*  Escribe un programa que solicite al usuario dos cadenas de texto. Compara las dos cadenas
    ignorando las mayúsculas. Si las cadenas son diferentes, combina ambas cadenas en una nueva.
    Convierte la cadena resultante a mayúsculas y muestra el resultado.
    */
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Introduce una cadena de texto: ");
        String cadena1 = sc.nextLine();
        
        System.out.print("Introduce otra cadena de texto: ");
        String cadena2 = sc.nextLine();
        
        String cadenaCombinada;
        
        if(!cadena1.equalsIgnoreCase(cadena2)){
            System.out.print("Las cadenas no son iguales.");
            cadenaCombinada = cadena1 + " " + cadena2; // También se puede hacer sin crear esta cadena en el mensaje impreso.
            System.out.println(" Resultado: " + cadenaCombinada.toUpperCase());
        }
        else{
            System.out.println("Las cadenas son iguales.");
        }
        
    }
    
}
