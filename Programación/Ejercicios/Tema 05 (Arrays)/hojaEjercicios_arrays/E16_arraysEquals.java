package hojaEjercicios_arrays;
import java.util.Arrays;

public class E16_arraysEquals {
    
    /* ENUNCIADO:
    Un profesor tiene dos arrays con las notas de un alumno correspondientes a dos evaluaciones:
        int[] notasEvaluacion1 = {7, 8, 6, 9, 5};
        int[] notasEvaluacion2 = {7, 8, 6, 9, 5};
    Se pide desarrollar un programa en Java que:
        ● Cree los dos arrays anteriores.
        ● Compare los dos arrays utilizando el operador ==
        ● Compruebe si ambos arrays son iguales utilizando Arrays.equals().
        ● Muestre por pantalla un mensaje indicando si las notas coinciden.
        ● Modifique una de las notas del segundo array y vuelva a realizar la comparación.
        ● Cree un tercer array con las mismas notas que el primero, pero en orden inverso, y
        comprueben si Arrays.equals() devuelve true o false.
    */
    
    public static void main(String[] args) {
        
        /* Cree los dos arrays anteriores */
        int[] notasEvaluacion1 = {7, 8, 6, 9, 5};
        int[] notasEvaluacion2 = {7, 8, 6, 9, 5};
        
        /* Compare los dos arrays utilizando el operador == */
        boolean iguales = notasEvaluacion1 == notasEvaluacion2;
        System.out.println("Los resultados coinciden: " + iguales);
        
        /* Compruebe si ambos arrays son iguales utilizando Arrays.equals() */
        System.out.println("Los resultados coinciden: " + Arrays.equals(notasEvaluacion1, notasEvaluacion2));
        
        /* Modifique una de las notas del segundo array y vuelva a realizar la comparación */
        notasEvaluacion2[3] = 8;
        System.out.println("Los resultados coinciden: " + Arrays.equals(notasEvaluacion1, notasEvaluacion2));
        
        /* Cree un tercer array con las mismas notas que el primero, pero en orden inverso, y
        comprueben si Arrays.equals() devuelve true o false */
        int[] notasEvaluacion3 = {5, 9, 6, 8, 7};
        System.out.println("Los resultados coinciden: " + Arrays.equals(notasEvaluacion1, notasEvaluacion3));
        
        /* Por lo que para comparar arrays con los mismos valores, debe usarse Arrays.equals, dado que compara si
        los valores son iguales, y te devuelve true si lo son o false si no. En cambio, si usas un booleano para
        comparar dos arrays mediante el comparador ==, este siempre te devolverá false porque la referencia de
        ambos arrays es siempre distinta. */
        
    }
    
}
