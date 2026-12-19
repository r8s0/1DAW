package pruebas;

public class prueba_char {

    public static void main(String[] args) {
        
        char c = 'g';
        
        if (Character.isLetter(c)){
            System.out.println(c + " es una letra."); // g
        }
        
        char mayuscula = Character.toUpperCase(c);
        System.out.println(mayuscula); // G
        
    }
    
}
