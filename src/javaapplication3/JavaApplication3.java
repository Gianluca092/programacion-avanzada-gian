
package javaapplication3;

public class JavaApplication3 {
public static void main(String[] args) {

        int suma = 0;
        int cantidad = 500;
        int numero;

        // Generar 500 números aleatorios y sumarlos
        for (int i = 0; i < cantidad; i++) {
            numero = (int)(Math.random() * (1000 - 1))+1 ; // entre 10 y 1000
            System.out.println("NUMERO "+i+": "+numero);
            suma += numero;
        }

        // Calcular promedio
        double promedio = (double) suma / cantidad;

        // Mostrar resultados
        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + promedio);
    }
}
