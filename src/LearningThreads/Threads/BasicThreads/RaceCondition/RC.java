package LearningThreads.Threads.BasicThreads.RaceCondition;

class MyRace {
    int count = 0;

    public void increment() {
        count++;
    }
}

public class RC {
    public static void main(String[] args) throws InterruptedException {

        MyRace r = new MyRace();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i <= 1000; i++) {
                r.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i <= 1000; i++) {
                r.increment();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Count = " + r.count);
    }
}