import java.util.Scanner;
import java.util.Stack;

public class Pilha {
    Stack<Character> pilha = new Stack<>();
    StringBuffer palavrainversa = new StringBuffer();

    public static void main(String[] palavra) {
        for(int cont=0; cont < palavra.lenght(); cont++){
            p.push(palavra.charAt(cont));
        }

        while(!p.isEmpty()){
            palavrainversa.append(p.pop());

        }

        return palavrainversa.toString();

 
    }

    public Boolean verifica(String palavra){
        if (palavra.IgnoreCase(inverte(palavra))) {
            return true;
         } else {
            return false
            }
            
        }
    }
   
}