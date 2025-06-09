
package br.cefetmg.inf.lab20250526;
import java.io.IOException;


public class PilhaArray {
    class Pilha {
    private Character itens[];
    private int quantidadeDeItens;
    
    public Pilha() {
        criar();
    }
    public Pilha(int tamanho) {
        criar(tamanho);
    }
    
    private void criar() {
        criar(10);
    }
    private void criar(int tamanho) {
        itens = new Character[tamanho];
    }
    
    public void empilhar(char item) {
        if(itens.length == quantidadeDeItens) {
            Character[] novosItens = new Character[itens.length + 10];
            System.arraycopy(itens, 0, novosItens, 0, itens.length);
            itens = novosItens;
        }
        
        itens[quantidadeDeItens] = item;
        quantidadeDeItens++;
    }
    
    public Character desempilhar() {
        if(estaVazia())
            return null;
        
        quantidadeDeItens--;
        return itens[quantidadeDeItens];
    }
    
    public boolean estaVazia() {
        return quantidadeDeItens() == 0;
    }
    
    public Character topo() {
        if(estaVazia())
            return null;
            
        return itens[quantidadeDeItens];
    }
    
    public int quantidadeDeItens() {
        return quantidadeDeItens;
    }
}

class ConsoleProgram {
    
    public void executar() {
        
        Pilha pilha = new Pilha();
        
        System.out.println(pilha.quantidadeDeItens());
        
        pilha.empilhar('a');
        pilha.empilhar('b');
        pilha.empilhar('c');
        
        System.out.println(pilha.quantidadeDeItens());
        
        while(!pilha.estaVazia()) {
            System.out.println(pilha.desempilhar());
        }
        
        System.out.println(pilha.quantidadeDeItens());
        
    }
    
}
}
