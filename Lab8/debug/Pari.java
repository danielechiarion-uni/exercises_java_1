public class Pari {
    public static void main(String[] args) {
        int i = 0; // missing semicolon

        while (i <= 10) {
            if (i % 2 == 0) { // missing comparing == symbol
                System.out.println(i);
            }
            i+=2; // missing counter increase
        }
    }
}
