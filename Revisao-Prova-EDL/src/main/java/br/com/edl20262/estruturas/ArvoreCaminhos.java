package br.com.edl20262.estruturas;

public class ArvoreCaminhos {
    private static class No {
        int valor;
        No esq, dir;
        No(int valor) { this.valor = valor; }
    }
    private final No[] nos;
    private No raiz;

    public ArvoreCaminhos(int capacidade) {
        nos = new No[capacidade];
    }

    public void criar(int id, int valor) {
        nos[id] = new No(valor);
    }

    public void definirRaiz(int id) { raiz = nos[id]; }

    public void ligar(int pai, int filho, boolean esquerda) {
        if (esquerda) nos[pai].esq = nos[filho];
        else nos[pai].dir = nos[filho];
    }

    public boolean temCaminho(long meta) {
        return temCaminho(raiz, meta);
    }

    private boolean temCaminho(No n, long restante) {
        if (n == null) return false;
        restante -= n.valor;
        if (n.esq == null && n.dir == null)
            return restante == 0;
        return temCaminho(n.esq, restante)
            || temCaminho(n.dir, restante);
    }
}
