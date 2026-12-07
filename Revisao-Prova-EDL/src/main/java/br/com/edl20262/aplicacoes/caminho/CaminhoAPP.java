package br.com.edl20262.aplicacoes.caminho;

import br.com.edl20262.estruturas.ArvoreCaminhos;

public class CaminhoAPP {
    public static void main(String[] args) {
        ArvoreCaminhos a = new ArvoreCaminhos(5);
        int[] valores = {5, 4, 8, 2, 1};
        for (int i = 0; i < valores.length; i++)
            a.criar(i, valores[i]);

        a.definirRaiz(0);
        a.ligar(0, 1, true);
        a.ligar(0, 2, false);
        a.ligar(1, 3, true);
        a.ligar(2, 4, false);

        System.out.println(a.temCaminho(11)); // true
        System.out.println(a.temCaminho(14)); // true
        System.out.println(a.temCaminho(9));  // false
    }
}
