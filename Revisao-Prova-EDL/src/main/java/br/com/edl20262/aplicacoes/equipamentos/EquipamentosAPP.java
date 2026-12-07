package br.com.edl20262.aplicacoes.equipamentos;

import br.com.edl20262.estruturas.ArvoreEquipamentos;

public class EquipamentosAPP {
    public static void main(String[] args) {
        ArvoreEquipamentos a = new ArvoreEquipamentos();
        a.inserir(50, "Microscopio");
        a.inserir(30, "Balanca");
        a.inserir(70, "Termometro");
        a.inserir(20, "Pipeta");
        a.inserir(40, "Centrifuga");

        System.out.println(a.buscar(40));
        System.out.println(a.inserir(40, "Duplicado"));
        System.out.println(a.buscar(99) == null
            ? "NAO_ENCONTRADO" : "ENCONTRADO");
        a.listarEmOrdem();
    }
}
