package hojaEjercicios_arrays;

public class E08_EncontrarValor_V1 {
    
    static int buscar(int t[], int clave){
        
        int i;
        boolean encontrado = false;
        
        for(i = 0; i < t.length && !encontrado; i++){
            
            if (t[i] == clave){
                encontrado = true;
            }
                
        }
        
        if (encontrado){
            System.out.println("El numero se encuentra en el array.");
            return i;
        }
        else{
            System.out.println("El numero no se encuentra en el array.");
            return -1;
        }
        
    }
    
    public static void main(String[] args) {
        int[] t = {1,5,15,45,90};
        
        System.out.println("En posicion, se devolvera el valor -1 si no se encuentra en el array, y la posicion del numero si se encuentra en el array.");
        System.out.println("");
        
        int clave1 = 14;
        System.out.println("El numero que se va a buscar es el " + clave1);
        System.out.println("Posicion: " + buscar(t, clave1));
        
        System.out.println("");
        
        int clave2 = 15;
        System.out.println("El numero que se va a buscar es el " + clave2);
        System.out.println("Posicion: " + buscar(t, clave2));
    }
    
}