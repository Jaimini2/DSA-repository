package OOPSRevisonAndImportantQuestions.multithreading.threadCommunication;

import java.util.concurrent.*;

public class CountDownLatchMain {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        int numberOfServices = 3;
        ExecutorService service = Executors.newFixedThreadPool(3);

        CountDownLatch latch = new CountDownLatch(numberOfServices);
        for (int i = 0; i < numberOfServices; i++) {
            new Thread((new DependentService(latch))).start();
        }

        latch.await(4,TimeUnit.SECONDS);

        System.out.println("All dependent services finished. Starting main service ....");
        service.shutdownNow();

    }
}

class DependentService implements Runnable {

    private CountDownLatch latch;

    DependentService(CountDownLatch latch) {
        this.latch = latch;
    }

    @Override
    public void run() {

        try {
            Thread.sleep(6000);
            System.out.println(Thread.currentThread().getName() +
                    "Service started ");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            latch.countDown();
        }
        latch.countDown();
    }
}
