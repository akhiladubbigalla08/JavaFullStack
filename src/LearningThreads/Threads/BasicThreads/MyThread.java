package LearningThreads.Threads.BasicThreads;

public class MyThread extends Thread {
    @Override
    public void run(){
        for(int i=1;i<=3;i++){
            try{
                Thread.sleep(2000);
                System.out.println(i+"i am a new thread");
            }
            catch(InterruptedException e)
            {
                System.out.println(e.getMessage());
            }
        }
    }
}
