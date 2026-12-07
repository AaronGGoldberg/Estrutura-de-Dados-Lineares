package br.com.edl20262.aplicacoes.revisao;

import br.com.edl20262.estruturas.Heap;

public class HeapRevisaoAPP {
    public static void main(String[] args) {
        Heap<Integer> min = new Heap<>(3, Integer::compare);
        Heap<Integer> max = new Heap<>(3,
            (a, b) -> Integer.compare(b, a));

        for (int v : new int[]{8, 3, 6}) {
            min.offer(v);
            max.offer(v);
        }
        System.out.println("peek: " + min.peek());
        System.out.println("poll: " + min.poll());
        while (!min.isEmpty()) System.out.println(min.poll());
        while (!max.isEmpty()) System.out.println(max.poll());

        Heap<Integer> top = new Heap<>(2, Integer::compare);
        for (int v : new int[]{6, 10, 3, 8}) {
            if (top.size() < 2) top.offer(v);
            else if (v > top.peek()) {
                top.poll();
                top.offer(v);
            }
        }
        while (!top.isEmpty()) System.out.println(top.poll());
    }
}
