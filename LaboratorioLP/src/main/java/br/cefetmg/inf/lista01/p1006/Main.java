
package br.cefetmg.inf.lista01.p1006;
import java.io.IOException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        double A, B, C, media;
        A = input.nextDouble();
        B = input.nextDouble();
        C = input.nextDouble();
        media = (A * 2 + B * 3 + C * 5) / 10;
        System.out.printf("MEDIA = %.1f\n",(media));    
        
 
    }
}
