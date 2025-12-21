package OOPSRevisonAndImportantQuestions.multithreading.threadCommunication;

import java.util.Comparator;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFutureMain {

    public static void main(String[] args) {

        CompletableFuture<String> completableFuture1 = CompletableFuture.supplyAsync(() ->{
            try {
                Thread.sleep(5000);
                System.out.println("Worker Thread started ...");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Ok";
        });

        CompletableFuture<String> completableFuture2 = CompletableFuture.supplyAsync(() ->{
            try {
                Thread.sleep(5000);
                System.out.println("Worker 2  Thread started ...");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return "Ok";
        });

        String s = null;
        try {
            Thread.sleep(5000);
            System.out.println("Main Thread  ..");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        s  = completableFuture1.getNow("Not started");

       CompletableFuture<Void> f =  CompletableFuture.allOf(completableFuture1,completableFuture2);

       f.join();
        System.out.println(s);
    }
}
