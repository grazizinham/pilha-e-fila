import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Fila {
     public static void main(String[] args) {
          Queue<String> filaprincipal = new LinkedList<>();

          filaprincipal.add("Pedido 1");
          filaprincipal.add("Pedido 2");
          filaprincipal.add("Pedido 3");

    System.out.println("Fila principal:"+ filaprincipal);
    Stack<String>filainvertida = new Stack<>();

    while (!filaprincipal.isEmpty()){
        filainvertida.push(filaprincipal.remove());
    }
    
    while (!filainvertida.isEmpty()){
        filaprincipal.add(filainvertida.pop());
    }
    System.out.println("Fila invertida:" + filaprincipal);
}
}