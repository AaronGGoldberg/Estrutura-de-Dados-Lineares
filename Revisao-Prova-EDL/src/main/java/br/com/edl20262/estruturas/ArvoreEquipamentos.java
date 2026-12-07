package br.com.edl20262.estruturas;

public class ArvoreEquipamentos {
    private static class No {
        int codigo;
        String descricao;
        No esq, dir;

        No(int codigo, String descricao) {
            this.codigo = codigo;
            this.descricao = descricao;
        }
    }
    private No raiz;

    public boolean inserir(int codigo, String descricao) {
        if (buscar(codigo) != null) return false;
        raiz = inserir(raiz, codigo, descricao);
        return true;
    }

    private No inserir(No n, int c, String d) {
        if (n == null) return new No(c, d);
        if (c < n.codigo) n.esq = inserir(n.esq, c, d);
        else n.dir = inserir(n.dir, c, d);
        return n;
    }

    public String buscar(int codigo) {
        No n = raiz;
        while (n != null) {
            if (codigo == n.codigo) return n.descricao;
            n = codigo < n.codigo ? n.esq : n.dir;
        }
        return null;
    }

    public void listarEmOrdem() { listar(raiz); }

    private void listar(No n) {
        if (n == null) return;
        listar(n.esq);
        System.out.println(n.codigo + " - " + n.descricao);
        listar(n.dir);
    }
}
