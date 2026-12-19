package pruebas;
import java.util.Scanner;

public class E02_profe {
    /* Escribir un programa que lea una cadena de texto y un caracter por 
    teclado y cuente cuantas veces aparece el caracter en la cadena. */
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduzca una palabra o frase: ");
        String frase = sc.next();
        System.out.print("Introduzca un caracter: ");
        char caracter = sc.next().charAt(0);
        
        int frecuencia = 0;
        for(int i = 0; i < frase.length(); i++){
            
        }
    }
    
}
