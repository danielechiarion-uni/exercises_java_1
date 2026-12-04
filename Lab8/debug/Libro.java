public class Libro {
    private String titolo;
    private int pagine;

    public Libro(String titolo, int pagine) {
        this.titolo = titolo;
        this.pagine = pagine;
    }

    public String getTitolo() {
        return titolo;
    }

    public int getPagine() {
        return pagine;
    }
}