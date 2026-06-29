package Queue;
//in priority queue smallest gest highest priority
import java.util.Comparator;
import java.util.PriorityQueue;

public class PQ {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Comparator.reverseOrder());//only reverse the output nit the priority
        pq.offer(2);
        pq.offer(4);
        pq.offer(9);
        pq.offer(5);
        pq.offer(1);
        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        PriorityQueue<Integer> pq2=new PriorityQueue<>();//only reverse the output nit the priority
        pq2.offer(2);
        pq2.offer(4);
        pq2.offer(9);
        pq2.offer(5);
        pq2.offer(1);
        System.out.println(pq2);
        System.out.println(pq2.poll());
        System.out.println(pq2.poll());
        System.out.println(pq2.poll());
        System.out.println(pq2.poll());
        System.out.println(pq2.poll());
        System.out.println(pq2.poll());
    }
}
