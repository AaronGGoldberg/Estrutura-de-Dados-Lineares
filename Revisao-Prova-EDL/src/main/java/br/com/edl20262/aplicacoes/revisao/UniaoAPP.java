package br.com.edl20262.aplicacoes.revisao;

import br.com.edl20262.estruturas.Heap;

public class UniaoAPP {
    public static void main(String[] args) {
        Heap<Long> h = new Heap<>(4, Long::compare);
        for (long v : new long[]{2, 3, 4, 6}) h.offer(v);
        long custo = 0;
        while (h.size() > 1) {
            long a = h.poll();
            long b = h.poll();
            long soma = a + b;
            custo += soma;
            h.offer(soma);
        }
        System.out.println(custo);
    }
}
