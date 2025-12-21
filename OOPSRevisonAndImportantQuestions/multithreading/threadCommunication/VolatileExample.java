package OOPSRevisonAndImportantQuestions.multithreading.threadCommunication;

class SharedObject {

    private volatile boolean flag = false;

    public void setFlagTrue(){
        System.out.println(Thread.currentThread().getName() + " made this flag true");
        flag = true;
    }

    public void printIfFlagTrue(){
        while (!flag){
            //do nothing
        }

        System.out.println("Flag is true !");
    }
}


public class VolatileExample {

    public static void main(String[] args) {
        SharedObject sharedObject = new SharedObject();

        Thread writerThread = new Thread(()->{
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
               Thread.currentThread().interrupt();
            }
            sharedObject.setFlagTrue();

        },"Writer Thread");

        Thread readerThread = new Thread(() -> sharedObject.printIfFlagTrue());

        writerThread.start();
        readerThread.start();
    }
}

