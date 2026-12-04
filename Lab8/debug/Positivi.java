public class Positivi {

    public static int contaPositivi(int[] a) {
        int conta = 0;

        for (int i = 0; i < a.length; i++) {
            /* previous instruction counts even 
            when the number is 0, otherwise return the 
            result without checking all the array. 
            Logical error now fixed. */
            if (a[i] > 0) {
                conta++;
            }
        }

        return conta;
    }

    public static void main(String[] args) {
        int[] valori = {3, -2, 0, 8, -4, 6};

        System.out.println(contaPositivi(valori));
    }
}
