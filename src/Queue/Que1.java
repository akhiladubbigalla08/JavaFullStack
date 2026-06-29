package Queue;
import java.util.LinkedList;
import java.util.Queue;
import java.util.*;

import static java.lang.System.exit;

public class Que1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Queue<Integer> q=new LinkedList<>();
        q.offer(1);
        q.offer(2);
        q.add(3);
        q.offer(4);
        System.out.println(q);
//        System.out.println(q.poll());
//        System.out.println(q);
//        System.out.println(q.remove());
//        System.out.println(q);
//        System.out.println(q.peek());
//        q.offer(5);
//        q.offer(6);
//        System.out.println(q);
//        System.out.println(q.peek());

  //      System.out.println("enter 1 to add and 2 to remove");
//        int value=sc.nextInt();
//        int addsong=sc.nextInt();
//        if(value==1){
//            System.out.println("added song:");
//            q.offer(addsong);
//            System.out.println(q);
//
//        }
//        else {
//            System.out.println("removed song:");
//            q.poll();
//        }
//
//            System.out.println("current song:");
//            System.out.println(q.peek());
//        }
//
//
//    }

while(true) {
    System.out.println("enter choice");
    System.out.println("1.add");
    System.out.println("2.remove");
    System.out.println("3.peak");
    System.out.println("4.exit");
    int choice=sc.nextInt();
    switch(choice) {
        case 1:
            q.add(sc.nextInt());
            break;
        case 2:
            q.remove();
            break;
        case 3:
            q.peek();
            break;
        case 4:
            exit(0);
    }
    System.out.println(q);

}
    }
}

