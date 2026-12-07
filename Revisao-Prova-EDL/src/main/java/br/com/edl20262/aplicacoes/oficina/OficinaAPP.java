package br.com.edl20262.aplicacoes.oficina;

import br.com.edl20262.estruturas.ArvoreBinaria;
import java.util.Scanner;

public class OficinaAPP {
    public static void main(String[] args) {
        ArvoreBinaria catalogo = new ArvoreBinaria();
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNext()) {
            String comando = scanner.next();
            if (comando.equals("FIM")) break;
            int valor = scanner.nextInt();

            switch (comando) {
                case "MODELO":
                    catalogo.inserir(valor);
                    break;
                case "DESCONTINUAR":
                    catalogo.remover(valor);
                    break;
                case "AJUSTAR":
                    Integer modelo = catalogo.maisProximo(valor);
                    if (modelo == null)
                        System.out.println("SEM_MODELO");
                    else
                        System.out.println(modelo);
                    break;
            }
        }
        scanner.close();
    }
}
