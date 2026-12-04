public class Massimo {

    public static int massimo(int a, int b) {
        /* previous max definition inside
        the if, else statement. 
        COMPILER ERROR */
        int max;
        if (a > b) {
            max = a;
        }
        else {
            max = b;
        }
        return max;
    }

    public static void main(String[] args) {
        int x = 12;
        int y = 7;
        /* return value of the method not saved anywhere. 
        Then max variable is used without being defined. 
        COMPILER ERROR */
        int max = massimo(x, y);

        System.out.println("Massimo = " + max);
    }
}
