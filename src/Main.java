public class Main {

    public static void main(String[] args) {
        int[] numeros = new int[10];

        // Llamamos al metodo indicando la clase donde está guardado
        Array.rellenararray(numeros);

        // Mostramos el array por pantalla
        System.out.println("Los números del array son:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posición " + i + ": " + numeros[i]);
        }
    }
}