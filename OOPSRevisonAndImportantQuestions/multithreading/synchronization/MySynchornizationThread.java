package OOPSRevisonAndImportantQuestions.multithreading.synchronization;

import OOPSRevisonAndImportantQuestions.multithreading.MyThread;

public class MySynchornizationThread extends Thread{

    private  Counter counter;
    public MySynchornizationThread(Counter counter){
        this.counter = counter;
    }

    @Override
    public void run() {
       for (int i =0 ; i < 100000;i++){
           counter.increment();
       }
    }
}
