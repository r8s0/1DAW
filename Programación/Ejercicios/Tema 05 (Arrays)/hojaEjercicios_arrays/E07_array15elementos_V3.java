package hojaEjercicios_arrays;
public class E07_array15elementos_V3 {
    
    static int[] crearArray(){
        
        int[] t = new int [15];
        
        for(int i = 0; i < t.length; i++){
            t[i] = (int) ((Math.random() * 100) + 1);
        }
        return t;
        
    }
    
    static int[] maximoYMinimo(int t[]){
        
        int valorMaximo = t[0];
        int valorMinimo = t[0];
        int[] valores = new int [2];
        
        for(int i = 1; i < t.length; i++){
         
            if(t[i] > valorMaximo){
                valorMaximo = t[i];
            }
            if(t[i] < valorMinimo){
                valorMinimo = t[i];
            }
            
        }
        valores[0] = valorMaximo;
        valores[1] = valorMinimo;
        return valores;
        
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
        
        int[] valor = maximoYMinimo(t);
        
        System.out.println("El valor maximo del array es: " + valor[0]);
        System.out.println("El valor minimo del array es: " + valor[1]);
        
    }    
    
}