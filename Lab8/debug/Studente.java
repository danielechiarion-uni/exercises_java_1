public class Studente {
    private String nome;
    private int voto;

    public Studente(String nome, int voto) {
        nome = nome;
        voto = voto;
    }

    public String getNome() {
        return nome;
    }

    public boolean promosso() {
        if (voto >= 18) // semicolon after the if generating a compiling error
            return true;

        return false;
    }
}
