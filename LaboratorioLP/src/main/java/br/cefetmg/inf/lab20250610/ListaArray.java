
package br.cefetmg.inf.lab20250610;

import java.util.Arrays;

public class ListaArray implements Lista {
    private int[] elementos;
    private int tamanho;

    public ListaArray() {
        elementos = new int[10];
        tamanho = 0;
    }

    private void garantirCapacidade() {
        if (tamanho >= elementos.length) {
            elementos = Arrays.copyOf(elementos, elementos.length * 2);
        }
    }

    public void inserirInicio(int item) {
        garantirCapacidade();
        for (int i = tamanho; i > 0; i--) {
            elementos[i] = elementos[i - 1];
        }
        elementos[0] = item;
        tamanho++;
    }

    public void inserirFim(int item) {
        garantirCapacidade();
        elementos[tamanho++] = item;
    }

    public boolean inserirPosicao(int posicao, int item) {
        if (posicao < 0 || posicao > tamanho) return false;
        garantirCapacidade();
        for (int i = tamanho; i > posicao; i--) {
            elementos[i] = elementos[i - 1];
        }
        elementos[posicao] = item;
        tamanho++;
        return true;
    }

    public Integer removerInicio() {
        if (estaVazia()) return null;
        int removido = elementos[0];
        for (int i = 0; i < tamanho - 1; i++) {
            elementos[i] = elementos[i + 1];
        }
        tamanho--;
        return removido;
    }

    public Integer removerFim() {
        if (estaVazia()) return null;
        return elementos[--tamanho];
    }

    public Integer removerPosicao(int posicao) {
        if (posicao < 0 || posicao >= tamanho) return null;
        int removido = elementos[posicao];
        for (int i = posicao; i < tamanho - 1; i++) {
            elementos[i] = elementos[i + 1];
        }
        tamanho--;
        return removido;
    }

    public Integer obterInicio() {
        if (estaVazia()) return null;
        return elementos[0];
    }

    public Integer obterFim() {
        if (estaVazia()) return null;
        return elementos[tamanho - 1];
    }

    public Integer obterPosicao(int posicao) {
        if (posicao < 0 || posicao >= tamanho) return null;
        return elementos[posicao];
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public int pesquisar(int item) {
        for (int i = 0; i < tamanho; i++) {
            if (elementos[i] == item) return i;
        }
        return -1;
    }

    public int tamanho() {
        return tamanho;
    }
}
