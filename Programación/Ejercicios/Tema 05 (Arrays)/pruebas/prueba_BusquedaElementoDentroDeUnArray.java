package pruebas;

public class prueba_BusquedaElementoDentroDeUnArray {
    
    public static int buscaValorEnArray(int[] t, int numero){
        
        int i;
        boolean encontrado = false;
        
        for(i = 0; i < t.length && !encontrado; i++){
            
            if (t[i] == numero){
                encontrado = true;
            }
                
        }
        
        if (encontrado){
            return i;
        }
        else{
            return -1;
        }
        
    }
    
    public static void main(String[] args) {
        int[] t = {1,5,15,45,90};
        
        System.out.println("Se devolvera el valor -1 si no se encuentra en el array, y la posicion del numero si se encuentra en el array.");
        System.out.println("");
        
        int numero1 = 14;
        System.out.println("El numero que se va a buscar es el " + numero1);
        buscaValorEnArray(t, numero1);
        System.out.println("El numero se encuentra en el array: " + buscaValorEnArray(t, numero1));
        
        System.out.println("");
        
        int numero2 = 15;
        System.out.println("El numero que se va a buscar es el " + numero2);
        buscaValorEnArray(t, numero2);
        System.out.println("El numero se encuentra en el array: " + buscaValorEnArray(t, numero2));
    }
}
