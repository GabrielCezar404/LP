
package br.cefetmg.inf.lista01.p1010;
import java.io.IOException;
import java.util.Scanner; 

public class Main {
    public static void main(String[] args) throws IOException {
 
        Scanner input = new Scanner(System.in);
        int Npeca1, CodPeca1, Npeca2, CodPeca2;
        double ValPeca1, ValPeca2;
        CodPeca1 = input.nextInt();
        Npeca1 = input.nextInt();
        ValPeca1 = input.nextDouble();
        CodPeca2 = input.nextInt();
        Npeca2 = input.nextInt();
        ValPeca2 = input.nextDouble();
        double ValPagar = (ValPeca1 * Npeca1 + ValPeca2 * Npeca2);
        System.out.printf("VALOR A PAGAR: R$ %.2f\n",(ValPagar));
 
    }
}
