
package br.cefetmg.inf.lab20250616;

import java.util.Arrays;

public class PilhaArray implements Pilha{
    private int[] elementos;
    private int topo;

    public PilhaArray() {
        elementos = new int[10];
        topo = 0;
    }

    public void empilhar(int item) {
        if (topo == elementos.length) {
            elementos = Arrays.copyOf(elementos, elementos.length * 2);
        }
        elementos[topo++] = item;
    }

    public Integer desempilhar() {
        if (estaVazia()) return null;
        return elementos[--topo];
    }

    public Integer obterNoTopo() {
        if (estaVazia()) return null;
        return elementos[topo - 1];
    }

    public boolean estaVazia() {
        return topo == 0;
    }

    public int tamanho() {
        return topo;
    }
}
