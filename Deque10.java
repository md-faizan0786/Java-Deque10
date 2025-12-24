import java.util.*;

public class Deque10 {
    public static void main(String args[]) {
        Deque<Integer> dq = new LinkedList<>();
        dq.addFirst(1);  //1
        dq.addFirst(2);   //2 1
        dq.addLast(3);   //2 1 3 
        dq.addLast(4);   //2 1 3 4
        dq.addLast(5);   // 2 1 3 4 5

        System.out.println(dq);

        dq.removeFirst();  //1 3 4 5
        System.out.println(dq);
    }
    
}
