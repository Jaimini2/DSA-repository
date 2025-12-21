package OOPSRevisonAndImportantQuestions.multithreading;

public class Thread1 extends Thread{
    @Override
    public void run() {

        for (int i =0 ; i < 1000000;i++){
            System.out.println(i + " Hello" + Thread.currentThread().getName());
        }
    }
}
