package OOPSRevisonAndImportantQuestions.multithreading.threadCommunication;

import java.lang.invoke.CallSite;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class Main2 {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService service = Executors.newFixedThreadPool(2);

        Callable callable1 = ()-> {
            System.out.println(" Task 1");
            Thread.sleep(1000);
            return 1;
        };
        Callable callable2 = ()-> {
            Thread.sleep(1000);
            System.out.println("Task 2 ");
            return 2;
        };

        Callable callable3 = ()-> {
            System.out.println("Task 3 ");
            Thread.sleep(1000);
            return 3;
        };

        List<Callable<Integer>>  list =Arrays.asList(callable1,callable2,callable3);

        List<Future<Integer>> futures = service.invokeAll(list,1,TimeUnit.SECONDS);

       Integer futureAny =  service.invokeAny(list);

        for (Future f : futures){
            try{
                System.out.println(f.get());
            }catch (CancellationException e){
                System.out.println("Caught Cancellation  Exception .." +
                        "for thread " +Thread.currentThread().getName());
            }catch (InterruptedException e){

            }catch (ExecutionException e){

            }

        }

        System.out.println("Hello World ");

        System.out.println("FUture Any that completed execution is " + futureAny);

        service.shutdown();
        Thread.sleep(1);
        System.out.println(service.isTerminated());
    }
}
