package OOPSRevisonAndImportantQuestions.multithreading.barclaysQuestion;

public class ThreadA implements Runnable{

    private Resource resource;

    ThreadA(Resource resource){
        this.resource = resource;
    }
    @Override
    public void run() {

        while (true) {
            synchronized (resource) {
                while (!resource.getTurn().equals("A")) {
                    try {
                        resource.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                if (resource.getCounter() > 8)break;
                System.out.print(resource.getCounter());
                resource.incrementCounter();
                resource.setTurn("B");
                resource.notifyAll();
            }

        }
    }
}

/*class ThreadA implements Runnable {
    private Resource resource;

    ThreadA(Resource resource) {
        this.resource = resource;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (resource) {
                while (!resource.getTurn().equals("A")) {
                    try { resource.wait(); } catch (InterruptedException e) {}
                }
                if (resource.getCounter() > 8) break;
                System.out.print(resource.getCounter());
                resource.incrementCounter();
                resource.setTurn("C");
                resource.notifyAll();
            }
        }
    }
}*/
