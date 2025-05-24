
package br.cefetmg.inf.lista01.p1008;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        int Nfuncionario, Htrabalho;
        double ValHora, Salario;
        Nfuncionario = input.nextInt();
        Htrabalho = input.nextInt();
        ValHora = input.nextDouble();
        Salario = (ValHora * Htrabalho);
        System.out.printf("NUMBER = %d\n",(Nfuncionario));
        System.out.printf("SALARY = U$ %.2f\n",(Salario));
        
 
    }
}
