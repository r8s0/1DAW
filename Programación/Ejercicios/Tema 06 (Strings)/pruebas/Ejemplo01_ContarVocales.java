package pruebas;

public class Ejemplo01_ContarVocales {
    
    /* EJEMPLO 1: Contar vocales de una frase */
    
    public static void main(String[] args) {
        
        String frase = "\"Hola, que tal\"";
        System.out.println("Frase original: " + frase);
        
        frase = frase.toLowerCase();
        int vocales = 0;
        
        for(int i = 0; i < frase.length(); i++){
            
            char c = frase.charAt(i);
            
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
                vocales++;
            }
            
        }
        System.out.println("Vocales: " + vocales);
        
    }  
    
}