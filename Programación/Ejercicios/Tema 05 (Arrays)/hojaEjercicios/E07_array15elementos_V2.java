package hojaEjercicios_arrays;

import java.util.Arrays;

public class E07_array15elementos_V2 {
    
    static int[] crearArray(){
        
        int[] t = new int [15];
        
        for(int i = 0; i < t.length; i++){
            t[i] = (int) ((Math.random() * 100) + 1);
        }
        return t;
        
    }
    
    static void sort(int t[]){
        Arrays.sort(t);
    }
    
    static int maximo(int t[]){
        
        int valorMaximo = t[(t.length - 1)];
        return valorMaximo;
        
    }
    
    static int minimo(int t[]){
        
        int valorMinimo = t[0];
        return valorMinimo;
        
    }
        
    public static void main(String[] args) {
        
        int[] t = crearArray();
        
        System.out.print("El array es: ");
        System.out.println(Arrays.toString(t));
        
        sort(t);
        System.out.print("El array ordenado es: ");
        System.out.println(Arrays.toString(t));
        
        int valorMaximo = maximo(t);
        System.out.println("El valor maximo del array es: " + valorMaximo);
        
        int valorMinimo = minimo(t);
        System.out.println("El valor minimo del array es: " + valorMinimo);
    }    
    
}