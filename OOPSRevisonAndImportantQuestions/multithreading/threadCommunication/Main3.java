package OOPSRevisonAndImportantQuestions.multithreading.threadCommunication;

import java.util.concurrent.*;

public class Main3 {

    public static void main(String[] args) {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
       ScheduledFuture<?> scheduledFuture1 =  scheduler.scheduleAtFixedRate(() ->
                System.out.println("Task executed after 5 seconds delay ! "),
                5,
                5,
                TimeUnit.SECONDS);

        ScheduledFuture<?> scheduledFuture2 = scheduler.scheduleWithFixedDelay(() ->
                        System.out.println("Task executed after 5 seconds delay ! "),
                5,
                5,
                TimeUnit.SECONDS);

        ScheduledFuture<?> scheduledFuture3 = scheduler.schedule(()-> {
                    System.out.println("Initiating shutdown ... ");
                    scheduler.shutdown();
                } ,
                20,
                TimeUnit.SECONDS);
    }
}
