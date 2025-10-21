package Arreglos.Ejercicios;
// Escriba instrucciones que realicen las siguientes operaciones con arreglos unidimensionales:
// a) Asignar cero a los 10 elementos del arreglo cuentas de tipo entero.
// b) Sumar uno a cada uno de los 15 elementos del arreglo bono de tipo entero.
// c) Imprimir los cinco valores del arreglo mejoresPuntuaciones de tipo entero en formato de columnas.
public class Ejercicio7_11 {
    public static void main(String[] args) {
        // a) Asignar cero a los 10 elementos del arreglo cuentas de tipo entero.
        int[] cuentas = new int[10];
        for (int i = 0; i < cuentas.length; i++) {
            cuentas[i] = 0;
        }

        // b) Sumar uno a cada uno de los 15 elementos del arreglo bono de tipo entero.
        int[] bono = new int[15];
        for (int i = 0; i < bono.length; i++) {
            bono[i] += 1;
        }

        // c) Imprimir los cinco valores del arreglo mejoresPuntuaciones de tipo entero en formato de columnas.
        int[] mejoresPuntuaciones = {95, 87, 92, 88, 100};
        System.out.printf("%-10s%-10s%-10s%-10s%-10s%n", "Punt1", "Punt2", "Punt3", "Punt4", "Punt5");
        for (int puntuacion : mejoresPuntuaciones) {
            System.out.printf("%-10d", puntuacion);
        }
        System.out.println();
    }
    
}
