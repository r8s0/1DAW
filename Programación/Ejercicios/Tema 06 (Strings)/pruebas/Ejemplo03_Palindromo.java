package pruebas;

public class Ejemplo03_Palindromo {
    
    /* EJEMPLO 2: Invertir una cadena */
    
    public static void main(String[] args) {
        
        String palabra = "Ana";
        System.out.println("String original: " + palabra);
        String minuscula = palabra.toLowerCase();
        String invertida = "";
        
        // For para recorrer la palabra del revés y construirla del revés en el String "invertida".
        for(int i = (palabra.length() - 1); i >= 0; i--){
            invertida = invertida + minuscula.charAt(i);
        }
        
        if(minuscula.equals(invertida)){
            System.out.println(palabra + " es un palindromo");
        }
        else {
            System.out.println(palabra + " no es un palindromo");
        }
        
    }
    
}