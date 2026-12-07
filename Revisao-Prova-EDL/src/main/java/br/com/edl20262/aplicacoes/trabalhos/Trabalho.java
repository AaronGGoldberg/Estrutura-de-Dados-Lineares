package br.com.edl20262.aplicacoes.trabalhos;

public class Trabalho {
    private final int id;
    private final int paginas;

    public Trabalho(int id, int paginas) {
        this.id = id;
        this.paginas = paginas;
    }

    public int getId() { return id; }
    public int getPaginas() { return paginas; }
}
