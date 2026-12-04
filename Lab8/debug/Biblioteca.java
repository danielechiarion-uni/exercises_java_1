public class Biblioteca {

    public static int contaLibriLunghi(Libro[] libri) {
        int conta = 0;

        for (int i = 0; i < libri.length; i++) { // previous Runtime Exception when condition is <=
            if (libri[i].getPagine() > 300)
                conta += 1; // LOGICAL ERROR. Before conta was 1, not incremented of 1
        }

        return conta;
    }

    public static Libro libroPiuLungo(Libro[] libri) {
        Libro max = libri[0];

        for (int i = 1; i < libri.length; i++) {
            if (libri[i].getPagine() > max.getPagine()) { // previous condition was for the minimum
                max = libri[i];
            }
        }

        return max; // previous method returned only the first book. LOGICAL ERROR  
    }

    public static void main(String[] args) {
        Libro[] libri = new Libro[3];

        libri[0] = new Libro("Dune", 600);
        libri[1] = new Libro("1984", 328);
        libri[2] = new Libro("Siddhartha", 152);

        System.out.println("Libri lunghi: "
                + contaLibriLunghi(libri));

        Libro max = libroPiuLungo(libri);

        System.out.println("Libro piu' lungo: "
                + max.getTitolo());
    }
}
