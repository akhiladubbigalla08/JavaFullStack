package LearningThreads.Threads.BasicThreads;

public class Main {
    public static void main(String[] args)throws InterruptedException {
        System.out.println("the creation of thread");
        MyThread t = new MyThread();
       // System.out.println(t.getState());
        t.start();
        for(int i=1;i<=3;i++){
            t.join();
            System.out.println(i);
       // System.out.println(t.getState());


        //System.out.println(Thread.currentThread().getName());

        }

    }
}
