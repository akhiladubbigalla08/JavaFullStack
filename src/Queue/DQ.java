package Queue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.DelayQueue;

public class DQ {
    public static void main(String[] args) {
        Deque<Integer> dq=new ArrayDeque<>();
        dq.addFirst(3);
        dq.addFirst(2);
        dq.addFirst(1);
        dq.addLast(4);
        dq.addLast(5);
        System.out.println(dq);
        dq.remove(3); //it is possible because we are reffering from arraydeque
        System.out.println(dq);
        System.out.println(dq.getLast());
        System.out.println(dq.isEmpty());
        System.out.println(dq.contains(1));
        System.out.println(dq.removeFirstOccurrence(2));
    }
}
