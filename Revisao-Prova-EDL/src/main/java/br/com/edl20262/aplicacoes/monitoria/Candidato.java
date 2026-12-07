package br.com.edl20262.aplicacoes.monitoria;

public class Candidato {
    private final int id;
    private final int nota;

    public Candidato(int id, int nota) {
        this.id = id;
        this.nota = nota;
    }

    public int getId() { return id; }
    public int getNota() { return nota; }
}
