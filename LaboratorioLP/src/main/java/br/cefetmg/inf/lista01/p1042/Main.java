
package br.cefetmg.inf.lista01.p1042;
import java.io.IOException;
import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        int A, B, C;
        A = input.nextInt();
        B = input.nextInt();
        C = input.nextInt();
        int[] numeros = {A, B, C};
        int[] original = {A, B, C};
        Arrays.sort(numeros);
        for (int num : numeros){
            System.out.println(num);
        } 
        System.out.println();
        for (int num : original){
            System.out.println(num);
        }
        
    }

}
