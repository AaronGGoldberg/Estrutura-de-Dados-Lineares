package br.com.edl20262.aplicacoes.monitoria;

import br.com.edl20262.estruturas.Heap;
import java.util.Scanner;
import java.util.Comparator;

public class MonitoriaAPP {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int k = scanner.nextInt();

        Comparator<Candidato> ordem = (a, b) -> {
            int p = Integer.compare(b.getNota(), a.getNota());
            if (p != 0) return p;
            return Integer.compare(a.getId(), b.getId());
        };

        Heap<Candidato> fila = new Heap<>(n, ordem);
        for (int i = 0; i < n; i++) {
            int id = scanner.nextInt();
            int nota = scanner.nextInt();
            fila.offer(new Candidato(id, nota));
        }

        for (int i = 0; i < k; i++) {
            System.out.println(fila.poll().getId());
        }
        scanner.close();
    }
}
