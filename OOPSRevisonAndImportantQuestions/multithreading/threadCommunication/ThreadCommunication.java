package OOPSRevisonAndImportantQuestions.multithreading.threadCommunication;

class SharedResource{
    int data;
    boolean hasData;

    public synchronized void produce(int data){

        while (hasData){
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        this.data = data;
        hasData = true;
        System.out.println("Produced :  " + data);
        notify();
        }

    public synchronized int consume(){
      while (!hasData){
          try {
              wait();
          } catch (InterruptedException e) {
              Thread.currentThread().interrupt();
          }
      }
       hasData = false;
      notify();
        System.out.println("consumed = "+ data);
      return data;
    }
}

class Producer implements Runnable{
    SharedResource sharedResource;

    public Producer(SharedResource sharedResource){
        this.sharedResource = sharedResource;
    }

    @Override
    public void run() {
        for (int i =0 ; i < 10; i++){
            sharedResource.produce(i);

        }
    }
}

class Consumer implements Runnable{

    SharedResource resource;

    public Consumer(SharedResource resource){
        this.resource = resource;
    }


    @Override
    public void run() {

        for (int i =0; i < 10;i++){
          int value =   resource.consume();
        }

    }
}
public class ThreadCommunication {
    public static void main(String[] args) {
        SharedResource resource = new SharedResource();

        Thread producerThread = new Thread(new Producer(resource));
        Thread consumerThread = new Thread(new Consumer(resource));

        producerThread.start();
        consumerThread.start();
    }
}
