
package br.cefetmg.inf.lab20250616;


public class FilaCircular implements Fila {
    private int[] elementos;
    private int inicio, fim, tamanho;

    public FilaCircular() {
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

    public void enfileirar(int item) {
        garantirCapacidade();
        elementos[fim] = item;
        fim = (fim + 1) % elementos.length;
        tamanho++;
    }

    public Integer desenfileirar() {
        if (estaVazia()) return null;
        int valor = elementos[inicio];
        inicio = (inicio + 1) % elementos.length;
        tamanho--;
        return valor;
    }

    public Integer obterNoInicio() {
        if (estaVazia()) return null;
        return elementos[inicio];
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public int tamanho() {
        return tamanho;
    }
}
