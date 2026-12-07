package br.com.edl20262.aplicacoes.trabalhos;

import br.com.edl20262.estruturas.Heap;
import java.util.Scanner;
import java.util.Comparator;

public class ImpressoraAPP {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        Comparator<Trabalho> ordem = (a, b) -> {
            int p = Integer.compare(a.getPaginas(), b.getPaginas());
            if (p != 0) return p;
            return Integer.compare(a.getId(), b.getId());
        };

        Heap<Trabalho> fila = new Heap<>(n, ordem);
        for (int i = 0; i < n; i++) {
            int id = scanner.nextInt();
            int paginas = scanner.nextInt();
            fila.offer(new Trabalho(id, paginas));
        }

        if (fila.isEmpty()) System.out.println("VAZIA");
        while (!fila.isEmpty()) {
            System.out.println(fila.poll().getId());
        }
        scanner.close();
    }
}
