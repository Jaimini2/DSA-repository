package OOPSRevisonAndImportantQuestions.multithreading.threadCommunication;

import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        long startTime = System.currentTimeMillis();
        ExecutorService executor = Executors.newFixedThreadPool(9);
        ExecutorService executorService = Executors.newSingleThreadExecutor();

       Future<Integer> future1 =  executor.submit(() -> {
           try {
               Thread.sleep(2000);
           } catch (InterruptedException e) {
               throw new RuntimeException(e);
           }
           System.out.println("Hello ");
           return 42;
       });
        Thread.sleep(1000);
       future1.cancel(false);
        System.out.println(future1.isCancelled());
        System.out.println(future1.isDone());


        if (future1.isDone()){
            System.out.println("Task is Done ");
        }

        executorService.shutdown();

        for (int i = 1; i < 10; i++) {
            int finalI = i;
           Future<?> future =  executor.submit(() -> {
                long result = factorial(finalI);
                System.out.println(result);

            });
        }
        executor.shutdown();
        try {
            while(!executor.awaitTermination(1, TimeUnit.SECONDS)){
                System.out.println("waiting ...");
            }

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Total time = " + (System.currentTimeMillis() - startTime));
    }

    private static long factorial(int n) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }
}
