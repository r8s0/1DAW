package hojaEjercicios_arrays;
public class E07_array15elementos_V1 {
    
    static int[] crearArray(){
        
        int[] t = new int [15];
        
        for(int i = 0; i < t.length; i++){
            t[i] = (int) ((Math.random() * 100) + 1);
        }
        return t;
        
    }
    
    static int maximo(int t[]){
        
        int valorMaximo = t[0];
        
        for(int i = 0; i < t.length; i++){
         
            if(t[i] > valorMaximo){
                valorMaximo = t[i];
            }
            
        }
        return valorMaximo;
        
    }
    
    static int minimo(int t[]){
        
        int valorMinimo = t[0];
        
        for(int i = 0; i < t.length; i++){
            
            if(t[i] < valorMinimo){
                valorMinimo = t[i];
            }

        }
        return valorMinimo;
        
    }
        
    public static void main(String[] args) {
        
        int[] t = crearArray();
        
        System.out.print("El array es: [");
        
        for(int i = 0; i < t.length; i++){
            
            if(i == (t.length - 1)){
                System.out.print(t[i]);
            }
            else{
                System.out.print(t[i] + ", ");
            }
            
        }
        System.out.println("]");
        
        int valorMaximo = maximo(t);
        System.out.println("El valor maximo del array es: " + valorMaximo);
        
        int valorMinimo = minimo(t);
        System.out.println("El valor minimo del array es: " + valorMinimo);
    }    
    
}