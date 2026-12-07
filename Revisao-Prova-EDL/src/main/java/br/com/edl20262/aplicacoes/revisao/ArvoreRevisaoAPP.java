package br.com.edl20262.aplicacoes.revisao;

import br.com.edl20262.estruturas.ArvoreBinaria;

public class ArvoreRevisaoAPP {
    public static void main(String[] args) {
        ArvoreBinaria a = new ArvoreBinaria();
        System.out.println("Vazia: " + a.altura());
        a.inserir(8);
        System.out.println("Um no: " + a.altura());

        int[] valores = {3, 10, 1, 6};
        for (int v : valores) a.inserir(v);
        System.out.println("PRE " + a.percurso("PRE"));
        System.out.println("EM " + a.percurso("EM"));
        System.out.println("POS " + a.percurso("POS"));
        System.out.println("LARG " + a.largura());

        for (int v : new int[]{1, 3, 8}) {
            a.remover(v);
            System.out.println("Retirou " + v + ": " + a.largura());
        }

        ArvoreBinaria cadeia = new ArvoreBinaria();
        for (int v = 1; v <= 5; v++) cadeia.inserir(v);
        System.out.println("Altura cadeia: " + cadeia.altura());
    }
}
