package OOPSRevisonAndImportantQuestions.multithreading.synchronization;

public class TestMain {

    public static void main(String[] args) {
        Counter counter = new Counter();

        MySynchornizationThread thread1 = new MySynchornizationThread(counter);
        MySynchornizationThread thread2 = new MySynchornizationThread(counter);

        thread1.start();
        thread2.start();
        try {
            thread1.join();
            thread2.join();
        }catch (Exception e){

        }

        System.out.println("Total count " + counter.getCount() );
    }
}
