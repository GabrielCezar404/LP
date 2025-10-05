
package br.cefetmg.inf.lab20250929;

import java.util.NoSuchElementException;


public class DequeCircular<T> implements Deque {
    public Object[] elementos;
    private int inicio;
    private int fim;
    private int tamanho;
    private int capacidade;
    
    public DequeCircular(int capacidade){
        
        this.capacidade = capacidade;
        this.elementos = new Object[capacidade];
        this.inicio = 0;
        this.fim = -1;
        this.tamanho = 0;
    }
    
    @Override
    public void inserirNoInicio(int item) {
        try{
            if(tamanho == capacidade)
                throw new IllegalStateException("Cheio");
            inicio = (inicio - 1 + capacidade) % capacidade;
            elementos[inicio] = item;
            tamanho++;
            if (fim == -1) fim = inicio;
        } catch (Exception e) {
            System.err.println("Erro ao inserir no início: " + e.getMessage());
        }
    }

    @Override
    public void inserirNoFim(int item) {
        try {
            if (tamanho == capacidade)
                throw new IllegalStateException("Cheio");
            fim = (fim + 1) % capacidade;
            elementos[fim] = item;
            tamanho++;
        } catch (Exception e) {
            System.err.println("Erro ao inserir no fim: " + e.getMessage());
        }    
    }

    @Override
    public Integer removerPrimeiro() {
        try {
            if (estaVazia())
                throw new NoSuchElementException("Deque vazia!");
            int valor = (Integer) elementos[inicio];
            elementos[inicio] = null;
            inicio = (inicio + 1) % capacidade;
            tamanho--;
            return valor;
        } catch (Exception e) {
            System.err.println("Erro ao remover do início: " + e.getMessage());
            return null;
        }    
    }

    @Override
    public Integer removerUltimo() {
        try {
            if (estaVazia())
                throw new NoSuchElementException("Deque vazia");
            int valor = (Integer) elementos[fim];
            elementos[fim] = null;
            fim = (fim - 1 + capacidade) % capacidade;
            tamanho--;
            return valor;
        } catch (Exception e) {
            System.err.println("Erro ao remover do fim: " + e.getMessage());
            return null;
        }    
    }

    @Override
    public Integer obterPrimeiro() {
        try {
            if (estaVazia())
                throw new EmptyDequeException("Deque vazia!");
            return (Integer) elementos[inicio];
        } catch (EmptyDequeException e) {
            System.err.println("Erro ao obter primeiro: " + e.getMessage());
            return null;
        }    
    }

    @Override
    public Integer obterUltimo() {
        try {
            if (estaVazia())
                throw new EmptyDequeException("Deque vazia!");
            return (Integer) elementos[fim];
        } catch (EmptyDequeException e) {
            System.err.println("Erro ao obter último: " + e.getMessage());
            return null;
        }
    }

    @Override
    public boolean estaVazia() {
        return tamanho == 0;
    }

    @Override
    public int tamanho() {
        return tamanho;
    }
    
    public T[] toArray() {
        if (estaVazia())
            throw new EmptyDequeException("Deque está vazia — não há elementos para converter em array!");

        T[] array = (T[]) new Object[tamanho];
        for (int i = 0; i < tamanho; i++) {
            array[i] = (T) elementos[(inicio + i) % capacidade];
        }
        return array;
    }
    
}
