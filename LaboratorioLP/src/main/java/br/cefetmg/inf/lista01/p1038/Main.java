
package br.cefetmg.inf.lista01.p1038;
import java.io.IOException;
import java.util.Scanner; 

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        int cod, qtd;
        double preco;
        cod = input.nextInt();
        qtd = input.nextInt();
        switch(cod){
            case 1:
                preco = 4.00;
                System.out.printf("Total: R$ %.2f\n",(qtd * preco));
                break;
            case 2:
                preco = 4.50;
                System.out.printf("Total: R$ %.2f\n",(qtd * preco));
                break;
            case 3:
                preco = 5.00;
                System.out.printf("Total: R$ %.2f\n",(qtd * preco));
                break;
            case 4:
                preco = 2.00;
                System.out.printf("Total: R$ %.2f\n",(qtd * preco));
                break;
            case 5:
                preco = 1.50;
                System.out.printf("Total: R$ %.2f\n",(qtd * preco));
                break;
        }
    }
}
