import java.util.ArrayDeque;
import java.util.Deque;
public class Cliente{
    int id;
    String name;
    Deque<String> docs;
        Cliente(int id, String name){
            this.id = id;
            this.name = name;
            docs = new ArrayDeque<>();
        
        }
        public void addDocument(String doc){
                docs.push(doc);
        }
        void attend(){
            while(!docs.isEmpty()){
                System.out.println("Retirando documento: " + docs.pop());
            }
        }
}