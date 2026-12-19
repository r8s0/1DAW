package hojaEjercicios_arrays;
public class E07_array15elementos_V4 {
    
    static int[] crearArray(){
        
        int[] t = new int [15];
        
        for(int i = (t.length - 1); i >= 0; i--){
            t[i] = (int) ((Math.random() * 100) + 1);
        }
        return t;
        
    }
    
    static int[] maximoYMinimo(int t[]){
        
        int valorMaximo = t[(t.length - 1)];
        int valorMinimo = t[(t.length - 1)];
        int[] valores = new int [2];
        
        for(int i = (t.length - 1); i >= 0; i--){
         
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
        
        for(int i = (t.length -1); i >= 0; i--){
            
            if(i == 0){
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