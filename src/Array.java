public class Array {

    public static void rellenararray(int[] lista) {
        for (int i = 0; i < lista.length; i++) {
            lista[i] = (int) (Math.random() * 20) + 1;
        }
    }
}
