
package br.cefetmg.inf.lab20250616;


public class DequeCircular implements Deque{
    private int[] elementos;
    private int inicio, fim, tamanho;

    public DequeCircular() {
        elementos = new int[10];
        inicio = fim = tamanho = 0;
    }

    private void garantirCapacidade() {
        if (tamanho == elementos.length) {
            int[] novo = new int[elementos.length * 2];
            for (int i = 0; i < tamanho; i++) {
                novo[i] = elementos[(inicio + i) % elementos.length];
            }
            elementos = novo;
            inicio = 0;
            fim = tamanho;
        }
    }

    public void inserirNoInicio(int item) {
        garantirCapacidade();
        inicio = (inicio - 1 + elementos.length) % elementos.length;
        elementos[inicio] = item;
        tamanho++;
    }

    public void inserirNoFim(int item) {
        garantirCapacidade();
        elementos[fim] = item;
        fim = (fim + 1) % elementos.length;
        tamanho++;
    }

    public Integer removerPrimeiro() {
        if (estaVazia()) return null;
        int valor = elementos[inicio];
        inicio = (inicio + 1) % elementos.length;
        tamanho--;
        return valor;
    }

    public Integer removerUltimo() {
        if (estaVazia()) return null;
        fim = (fim - 1 + elementos.length) % elementos.length;
        int valor = elementos[fim];
        tamanho--;
        return valor;
    }

    public Integer obterPrimeiro() {
        if (estaVazia()) return null;
        return elementos[inicio];
    }

    public Integer obterUltimo() {
        if (estaVazia()) return null;
        return elementos[(fim - 1 + elementos.length) % elementos.length];
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public int tamanho() {
        return tamanho;
    }
}
