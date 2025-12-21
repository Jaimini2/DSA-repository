package OOPSRevisonAndImportantQuestions.multithreading;

public class MyThread extends Thread{

    MyThread(String name){
        super(name);
    }

    @Override
    public void run(){
        System.out.println("RUNNING");

        for (int i =0 ; i < 5 ; i++){

            for (int j =0 ; j < 100000;j++){
                String a = " , " + "a";
            }
            System.out.println(Thread.currentThread().getName() + " Name " +
                 " : Priority " +    Thread.currentThread().getPriority() +
                    " Count :  " + i);

            try{
                Thread.sleep(1000);
               for (int j = 0 ; j < 2;j++){
                   System.out.println();
               }
            }catch (InterruptedException e){
                System.out.println(" Interrupted excpetion " + e.getMessage());
            }
        }
    }
    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread("THREAD1");

        MyThread t2 = new MyThread("THREAD2");

        MyThread t3 = new MyThread("THREAD3");

        t1.setPriority(Thread.MAX_PRIORITY);
        t1.start();


        t2.setDaemon(true);
        t3.setDaemon(true);
       t2.setPriority(Thread.NORM_PRIORITY);
       t2.start();
       t3.setPriority(Thread.MIN_PRIORITY);
       t3.start();

        Thread.sleep(1000);


      /*  System.out.println(t1.getState());
        t1.join();
        System.out.println(t1.getState());*/
    }
}
