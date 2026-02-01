import java.util.Queue;
import java.util.LinkedList;

public class CustomerQueue {
    public static void main(String[] args) {


        Queue<String> queue = new LinkedList<String>();

        queue.offer("Karen");
        queue.offer("Chad");
        queue.offer("Steve");
        queue.offer("Harold");

        queue.poll();
        queue.peek();


        System.out.println(queue);
    }
}
