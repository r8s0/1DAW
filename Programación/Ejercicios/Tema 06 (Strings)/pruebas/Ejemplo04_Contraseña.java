package pruebas;

public class Ejemplo04_Contraseña {
    
    /* EJEMPLO 4: Analizar una contraseña */
    
    public static void main(String[] args) {
        
        String contraseña = "1DAW2026";
        int mayusculas = 0;
        int minusculas = 0;
        int digitos = 0;
        
        // For para recorrer el String "contraseña".
        for(int i = 0; i < contraseña.length(); i++){
            
            char c = contraseña.charAt(i);
            
            if(Character.isUpperCase(c)){
                mayusculas++;
            }
            else if (Character.isLowerCase(c)){
                minusculas++;
            }
            else if (Character.isDigit(c)){
                digitos++;
            }
            
        }
        System.out.println("Mayusculas: " + mayusculas);
        System.out.println("Minusculas: " + minusculas);
        System.out.println("Digitos: " + digitos);
        
    }
    
}
