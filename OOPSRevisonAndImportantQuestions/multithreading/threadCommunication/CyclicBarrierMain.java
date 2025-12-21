package OOPSRevisonAndImportantQuestions.multithreading.threadCommunication;

import java.util.concurrent.*;

public class CyclicBarrierMain {

    public static void main(String[] args) throws BrokenBarrierException, InterruptedException, TimeoutException {

        int numOfThreads = 3;
        ExecutorService executorService = Executors.newFixedThreadPool(numOfThreads);
        CyclicBarrier cb = new CyclicBarrier(numOfThreads);

        executorService.submit(new CyclicBarrierService(cb));
        executorService.submit(new CyclicBarrierService(cb));
        executorService.submit(new CyclicBarrierService(cb));


        System.out.println("Main");

        System.out.println(cb.getNumberWaiting());

        cb.reset();

        executorService.shutdown();
    }
}

class CyclicBarrierService implements Callable<String> {

    private final CyclicBarrier cb;

    CyclicBarrierService(CyclicBarrier cb) {
        this.cb = cb;
    }

    @Override
    public String call() throws Exception {
        System.out.println(Thread.currentThread().getName() + " service started ... ");
        Thread.sleep(6000);
        System.out.println("Current thread is " + Thread.currentThread().getName() + " and it is waiting at the barrier .");

        cb.await();
        return "ok";
    }

}
