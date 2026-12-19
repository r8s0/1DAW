package hojaEjercicios_arrays;

public class E08_EncontrarValor_V3 {
    
    /* ENUNCIADO:
    -- Escribe la función: buscar t , clave) . que busca de forrna secuencial
    en la tabla t el valor clave. En caso de encontrarlo, devuelve en qué 
    posición lo encuentra; y en caso contrario. devolverá —1.
    -- V3: busca la primera y la última ocurrencia del valor clave en el array t.
    */
    
    /**
     * Funcion imprimirResultados
     * Imprime el mensaje de las posiciones de la primera y ultima ocurrencia.
     * @param t - Es la tabla de los numeros principales.
     * @param claves - Es la tabla que almacena todos los numeros que se quieren buscar dentro de la tabla "t".
     */
    static void imprimirResultados(int t[], int[] claves){
        
        for(int i = 0; i < claves.length; i++){
            int[] posiciones = buscar(t, claves[i]);
            System.out.println("El numero que se va a buscar es el " + claves[i]);
            System.out.println("Posiciones: ");
            System.out.println("Primera posicion: " + posiciones[0]);
            System.out.println("Ultima posicion: " + posiciones[1]);
            System.out.println("");
        }
        
    }
    
    /**
     * Funcion buscar
     * Busca la primera y la última ocurrencia del valor clave en el array t.
     * @param t - Es la tabla de los numeros principales.
     * @param clave - Es el numero que se busca dentro de la tabla "t".
     * @return Devuelve la tabla "posiciones" con la primera y ultima posicion de la ocurrencia. Si no se encuentra ninguna posicion de ocurrencia se devolvera el valor -1.
     */
    static int[] buscar(int t[], int clave){
        
        int[] posiciones = new int[2];
        int i;
        int primeraPosicion = -1;
        int ultimaPosicion = -1;
        boolean primeraOcurrencia = false;
        
        for(i = 0; i < t.length; i++){
            
            if (t[i] == clave) {
                
                if (!primeraOcurrencia){
                    primeraPosicion = i;
                    ultimaPosicion = i;
                    primeraOcurrencia = true;
                }
                else {
                    ultimaPosicion = i;
                }
                
            }
                
        }
        posiciones[0] = primeraPosicion;
        posiciones[1] = ultimaPosicion;
        return posiciones;        
    }
        
    /**
     * Funcion main
     * Declara la tabla "t" y la tabla "claves", y llama a las funciones necesarias para imprimir los resultados.
     * @param args 
     */
    public static void main(String[] args) {
        
        int[] t = {1,5,15,45,90,15,5,1,6};
        int[] claves = {14, 15, 45, 6};
        
        System.out.println("En posiciones, se devolvera el valor -1 si no se encuentra en el array, y la primera y última ocurrencia del numero si se encuentra en el array.");
        System.out.println("");
        
        imprimirResultados(t, claves);
        
    }
    
}