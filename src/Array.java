public class Array {

    public static void rellenararray(int[] lista) {
        for (int i = 0; i < lista.length; i++) {
            lista[i] = (int) (Math.random() * 20) + 1;
        }
    }
    // Metodo para imprimir
    public static void imprimirarray(int[] lista) {
        System.out.println("Los elementos del array son:");
        for (int i = 0; i < lista.length; i++) {
            System.out.print(lista[i] + " ");
        }
        System.out.println();
    }
    // Método inventado copia1
    public static void nuevometodo1() {
        System.out.println("¡adios desde la copia 1!");
    }
    // Metodo inventado copia1
    public static void nuevometodo2() {
        System.out.println("¡ADIOS desde la copia 2!");
    }
}
