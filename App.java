import java.util.ArrayDeque;
import java.util.Queue;

public class App {
    public static void main(String[] args) {
        Queue <Cliente> queue = new ArrayDeque<>();
        Cliente c1 = new Cliente(1, "Carlos");
        c1.addDocument("Doc1");
        queue.offer(c1);

        Cliente c2 = new Cliente(2, "Maria");
        c2.addDocument("Doc2");
        queue.offer(c2);
        Cliente c3 = new Cliente(3, "Jose");
        c3.addDocument("Doc3");
        queue.offer(c3);

        for(int i = 0; i < 3; i++){
            Cliente atendido = queue.poll();
            System.out.println("Doc de: " + atendido.name);
            if(!queue.isEmpty()){
                System.out.println("Siguiente en la fila: " + queue.peek().name);
            }
            atendido.attend();
        }
    }
}
