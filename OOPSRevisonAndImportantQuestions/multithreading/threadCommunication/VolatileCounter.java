package OOPSRevisonAndImportantQuestions.multithreading.threadCommunication;

import java.util.concurrent.atomic.AtomicInteger;

public class VolatileCounter {
    private int  counter = 0;

    public synchronized void increment(){
        counter++;
    }

    public int getCounter(){
        return counter;
    }

    public static void main(String[] args) throws InterruptedException {
        VolatileCounter vc = new VolatileCounter();
        Thread t1 = new Thread(() -> {
            for (int i =0 ;i < 10000;i++){
                vc.increment();
            }
        },"Writer Thread 1");

        Thread t2 = new Thread(() ->{
            for (int i =0 ; i < 10000;i++){
                vc.increment();
            }
        },"Writer Thread 2 ");

        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(vc.getCounter());

    }

}
