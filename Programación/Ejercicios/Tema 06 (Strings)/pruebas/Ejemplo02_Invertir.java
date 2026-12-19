package pruebas;

public class Ejemplo02_Invertir {
    
    /* EJEMPLO 2: Invertir una cadena */
    
    public static void main(String[] args) {
        
        String original = "\"Java\"";
        System.out.println("String original: " + original);
        
        String invertida = "";
        
        for(int i = (original.length() - 1); i >= 0; i--){
            invertida = invertida + original.charAt(i);
        }
        System.out.println("String invertido: " + invertida);
        
    }
    
}