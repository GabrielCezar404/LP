
package br.cefetmg.inf.lista01.p1007;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        int A, B, C, D, diferenca;
        A = input.nextInt();
        B = input.nextInt();
        C = input.nextInt();
        D = input.nextInt();
        diferenca = (A * B - C * D);
        System.out.printf("DIFERENCA = %d\n",(diferenca));
        
 
    }
}
