
package br.cefetmg.inf.lista03.p1038;
import java.io.IOException;
import java.util.Scanner;

class Lanche{
    private int cod;
    private String esp;
    private double preco;
    
    public void setLanche(int cod, String esp, double preco){
        this.cod = cod;
        this.esp = esp;
        this.preco = preco;     
    }
    public double getPreco() {
        return this.preco;
    }
}

class Cardapio{
    private Lanche[] lanches;
    private int qtdlanches;
    
    public void criarCardapio(){
        adicionarLanche(1, "Cachorro Quente", 4.0);
        adicionarLanche(2, "X-Salada", 4.5);
        adicionarLanche(3, "X-Bacon", 5.0);
        adicionarLanche(4, "Torrada simples", 2.0);
        adicionarLanche(5, "Refrigerante", 1.5);
    }
    public void adicionarLanche(int cod, String esp, double preco){
        if(lanches.length == qtdlanches){
            Lanche[] novoCardapio = new Lanche[qtdlanches + 5];
            if(qtdlanches > 0){
                System.arraycopy(lanches, 0, novoCardapio, 0, qtdlanches);
                lanches = novoCardapio;
            }
        }    
            Lanche novoLanche = new Lanche();
            novoLanche.setLanche(cod, esp, preco);
            lanches[qtdlanches] = novoLanche;
            qtdlanches++; 
    }
    public Lanche getLanche(int index){
        if(index >= 0 && index < qtdlanches) return lanches[index];
        return null;
    }
    
    public Cardapio() {
        this.lanches = new Lanche[5];
    }
}

class Pedido{
    private Lanche lanche;
    private int qtd;
    
    public void setPedido(Cardapio cardapio, int cod, int qtd) {
        Lanche lanchePedido = cardapio.getLanche(cod - 1);
        this.lanche = lanchePedido;
        this.qtd = qtd;
    }
    
    public double calcularTotal() {
        return qtd * lanche.getPreco();
    }
}

class ConsoleProgram {
    public void executar() {
        Cardapio cardapio = new Cardapio();
        cardapio.criarCardapio();

        Scanner scan = new Scanner(System.in);
        
        int cod = scan.nextInt();
        int qtd = scan.nextInt();

        Pedido pedido = new Pedido();
        pedido.setPedido(cardapio, cod, qtd);

        double total = pedido.calcularTotal();
        
        System.out.printf("Total: R$ %.2f\n", total);
    }
}

public class Main {
    public static void main(String[] args) throws IOException {
 
        ConsoleProgram programa = new ConsoleProgram();
        programa.executar();
    }
}
