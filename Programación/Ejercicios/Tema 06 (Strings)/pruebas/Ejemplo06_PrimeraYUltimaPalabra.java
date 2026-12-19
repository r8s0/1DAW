package pruebas;


public class Ejemplo06_PrimeraYUltimaPalabra {
    
    /* EJEMPLO 6: contar palabras y mostrar la primera y la última */
    
    public static void main(String[] args) {
        
        String frase = "   A programar se aprende programando   ";
        frase = frase.strip();
        String[] palabras = frase.split(" ");
        
        System.out.println("Palabras: " + palabras.length);
        System.out.println("Primera palabra: " + palabras[0]);
        System.out.println("Ultima palabra: " + palabras[(palabras.length - 1)]);
    
    }
    
}
