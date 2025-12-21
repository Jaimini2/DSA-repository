package OOPSRevisonAndImportantQuestions.multithreading.barclaysQuestion;

import com.sun.tools.javac.Main;

public class MainThread {

    public static void main(String[] args) throws InterruptedException {
        MainThread mt = new MainThread();
        Resource resource = new Resource();

        Thread threadA = new Thread(new ThreadA(resource));
        Thread threadB = new Thread(new ThreadB(resource));
        Thread threadC = new Thread(new ThreadC(resource));

        threadA.start();
        threadB.start();
        threadC.start();

    }
}
