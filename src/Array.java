public class Array {

    public static void rellenararray(int[] lista) {
        for (int i = 0; i < lista.length; i++) {
            lista[i] = (int) (Math.random() * 20) + 1;
        }
    }
    public static void sumararray(int[] lista) {
        int suma = 0;
        // Recorremos el array sumando cada número
        for (int i = 0; i < lista.length; i++) {
            suma += lista[i];
        }
        // Mostramos el resultado final por pantalla
        System.out.println("La suma de todos los elementos es: " + suma);
    }
    // Metodo inventado copia1
    public static void nuevometodo2() {
        System.out.println("¡ADIOS desde la copia 2!");
    }
}
