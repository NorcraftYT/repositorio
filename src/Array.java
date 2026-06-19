public class Array {

    public static void rellenararray(int[] lista) {
        for (int i = 0; i < lista.length; i++) {
            lista[i] = (int) (Math.random() * 20) + 1;
        }
    }

    // Método para imprimir
    public static void imprimirarray(int[] lista) {
        System.out.println("Los elementos del array son:");
        for (int i = 0; i < lista.length; i++) {
            System.out.print(lista[i] + " ");
        }
        System.out.println();
    }
}
