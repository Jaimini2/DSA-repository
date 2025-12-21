package OOPSRevisonAndImportantQuestions.multithreading;

public class BasicThread {

    public static void main(String[] args) {

        Thread1 th1 = new Thread1(); // new
        th1.start(); //Runnable state

        Thread th = new Thread(new Thread2());
        th.start();

        for (int i =0 ; i < 100000000;i++){
            System.out.println(i + " Hello " + Thread.currentThread().getName());
        }
    }
}
