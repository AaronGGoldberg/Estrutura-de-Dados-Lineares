package br.com.edl20262.aplicacoes.versionador;

import br.com.edl20262.estruturas.ArvoreBinaria;
import java.util.Scanner;

public class VersionadorAPP {
    public static void main(String[] args) {
        ArvoreBinaria versionador = new ArvoreBinaria();
        Scanner scanner = new Scanner(System.in);
        int q = scanner.nextInt();

        for (int i = 0; i < q; i++) {
            String comando = scanner.next();
            int valor = scanner.nextInt();
            switch (comando) {
                case "PUBLICAR":
                    versionador.inserir(valor);
                    break;
                case "RETIRAR":
                    versionador.remover(valor);
                    break;
                case "INSTALAR":
                    Integer versao = versionador.procuraVersao(valor);
                    if (versao == null)
                        System.out.println("INCOMPATIVEL");
                    else
                        System.out.println(versao);
                    break;
            }
        }
        scanner.close();
    }
}
