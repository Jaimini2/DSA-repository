package OOPSRevisonAndImportantQuestions.multithreading.synchronization;

import OOPSRevisonAndImportantQuestions.multithreading.Thread1;
import OOPSRevisonAndImportantQuestions.multithreading.Thread2;

import javax.swing.*;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {

    private int balance = 700;

    private final Lock lock = new ReentrantLock();

    public void withDraw(int amount) {
        System.out.println(Thread.currentThread().getName() + " attempting to withdraw " + amount);

        try {
            if (lock.tryLock(1000, TimeUnit.MILLISECONDS)){
                if (balance >= amount){
                    try{
                        System.out.println(Thread.currentThread().getName() + "proceeding with with drawal ");
                        Thread.sleep(3000);
                        balance -= amount;
                        System.out.println(Thread.currentThread().getName() + " completed withdrawal.Remaining balance :  " + balance);
                    }catch (Exception e){

                    }finally {
                        lock.unlock();
                    }
                }else{
                    System.out.println(Thread.currentThread().getName() + "insufficient balance ");
                }
            }else{
                System.out.println("could not acquire the lock ,will try again later ");
            }
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }

}
