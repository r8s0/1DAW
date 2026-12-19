package pruebas;
import java.util.Scanner;

public class E01_profe {
    
    /* Escribir un programa que pida al usuario una palabra y cuente cuantas 
    vocales y cuantas consonantes tiene y mostrar el resultado en pantalla. */
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduzca una palabra: ");
        String palabra = sc.nextLine().toLowerCase();
        int vocales = 0;
        int consonantes = 0;
        int noLetras = 0;
        
        for(int i = 0; i < palabra.length(); i++){
            
            char c = palabra.charAt(i);
            
            if(Character.isLetter(c)){
                
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                    vocales++;
                }
                else {
                    consonantes++;
                }
                
            }
   
        }
        System.out.println("Vocales: " + vocales);
        System.out.println("Consonantes: " + consonantes);
        
    }
    
}
