package actividadesResueltas;

import java.util.Arrays;

public class act5_12_tablaBidimensional {
    
    /* ENUNCIADO:
    Crear una tabla bidimensional de longitud 3 x 4 y rellenarla de la siguiente forma: el ele-
    mento de la posición [n][m] debe contener el valor 10 x n + m. Después se debe mos-
    trar su contenido.*/
    
    public static void main(String[] args) {
        
        int [][] t = new int[3][4];
        
        // For para asignar los valores de la tabla
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 4; j++){
                t[i][j] = 10 * i + j;
            }
        }
        
        System.out.println("Estructura de la tabla: ");
        // For para imprimir las filas de la tabla.
        for(int fila = 0; fila < 3; fila++){
            System.out.println(Arrays.toString(t[fila]));
        }
        
    }
}
