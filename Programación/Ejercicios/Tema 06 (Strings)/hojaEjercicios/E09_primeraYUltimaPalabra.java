package hojaEjercicios;
import java.util.Scanner;

public class E09_primeraYUltimaPalabra {
    
    /*  Escribe un programa que:
    ○ Solicite al usuario un texto que contenga varias palabras separadas por espacios.
    ○ Extraiga la primera y última palabra del texto leído (ignorando los caracteres blancos del
    principio y final de la cadena). Pista: puedes usar split() para hacer esto.
    ○ Cambie la primera letra de cada palabra extraída a mayúscula, utilizando el método static
    String capitalizarPrimeraLetra(String palabra), que recibe una cadena y la devuelve con la
    primera letra en mayúsculas. Pista: utiliza una combinación de substring() y toUpperCase().
    */
    
    static String capitalizarPrimeraLetra(String palabra){
        
        String primeraLetra = palabra.substring(0, 1).toUpperCase();
        String resto = palabra.substring(1).toLowerCase();
        String palabraCapitalizada = primeraLetra + resto;
        return palabraCapitalizada;
        
    }
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Introduce una cadena con varias palabras separadas por espacios: ");
        String frase = sc.nextLine();
        frase = frase.strip();
        
        String[] palabras = frase.strip().split("\\s+");
        
        String primeraPalabra = palabras[0];
        String ultimaPalabra = palabras[(palabras.length - 1)];
        
        System.out.println("Primera palabra: " + capitalizarPrimeraLetra(primeraPalabra));
        System.out.println("Ultima palabra: " + capitalizarPrimeraLetra(ultimaPalabra));
    }
    
}