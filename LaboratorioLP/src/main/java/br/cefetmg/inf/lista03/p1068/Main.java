
package br.cefetmg.inf.lista03.p1068;
import java.io.IOException;
import java.util.*; 

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            Stack<Character> pilha = new Stack<>();
            boolean correto = true;

            for (char ch : linha.toCharArray()) {
                if (ch == '(') pilha.push(ch);
                else if (ch == ')') {
                    if (pilha.isEmpty()) {
                        correto = false;
                        break;
                    } else pilha.pop();
                }
            }

            if (correto && pilha.isEmpty()) System.out.println("correct");
            else System.out.println("incorrect");
        }
        
 
    }
}
