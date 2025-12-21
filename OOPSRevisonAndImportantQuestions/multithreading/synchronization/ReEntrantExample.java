package OOPSRevisonAndImportantQuestions.multithreading.synchronization;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReEntrantExample {

    private final Lock lock = new ReentrantLock();

    public void outerMethod() {
        try {
            lock.lockInterruptibly();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        try {
            System.out.println("Outer method ");
            innerMethod();
            System.out.println("Outer method has still acquired the lock ");

        } finally {
            lock.unlock();
        }
    }

    public void innerMethod() {
        lock.lock();
        try {
            System.out.println("inner method");
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        ReEntrantExample re = new ReEntrantExample();
        re.outerMethod();
    }
}
