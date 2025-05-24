
package br.cefetmg.inf.lista02.p1134;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
 
        Scanner sc = new Scanner(System.in);
        int alcool = 0, gasolina = 0, diesel = 0;

        while (true) {
            int tipo = sc.nextInt();

            if (tipo == 1) alcool++;
            else if (tipo == 2) gasolina++;
            else if (tipo == 3) diesel++;
            else if (tipo == 4) break;
        }

        System.out.println("MUITO OBRIGADO");
        System.out.println("Alcool: " + alcool);
        System.out.println("Gasolina: " + gasolina);
        System.out.println("Diesel: " + diesel);
 
    }
}
