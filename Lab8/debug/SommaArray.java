public class SommaArray {
    public static void main(String[] args) {
        int[] a = {4, 7, 2, 9, 3};
        int somma = 0;

        for (int i = 0; i < a.length; i++) { // possible ArrayIndexOutOfBoundsException corrected
            System.out.println(a[i]);
            somma += a[i]; // increment the sum, and not replace it with the latest value
        }

        System.out.println("Somma = " + somma);
    }
}
