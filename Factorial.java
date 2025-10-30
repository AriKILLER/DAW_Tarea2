/**
 * Clase que proporciona un método para calcular el factorial de un número entero no negativo.
 */
public class Factorial {
    /**
     * Método principal para ejecutar un ejemplo de cálculo de factorial.
     * @param args
     */
    public static void main(String[] args) {
        /**
         * Ejemplo de uso: calcular el factorial de 5
         * Resultado esperado: 120
         */
        int numero = 5;
        long resultado = factorial(numero);
        System.out.println("El factorial de " + numero + " es: " + resultado);
    }

    /**
     * Calcula el factorial de un número entero no negativo.
     *
     * @param n El número del cual se desea calcular el factorial.
     * @return El factorial de n.
     * @throws IllegalArgumentException Si n es negativo.
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("No puede ser negativo");
        }
        long factorial = 1;
        for (int i = 2; i <= n; i++) {
            factorial *= i;
        }
        return factorial;
    }
}