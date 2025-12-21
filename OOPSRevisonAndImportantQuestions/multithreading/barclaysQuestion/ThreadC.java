package OOPSRevisonAndImportantQuestions.multithreading.barclaysQuestion;

/*public class ThreadC implements Runnable{
    private Resource resource;

    ThreadC(Resource resource){
        this.resource = resource;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (resource) {
                while (!resource.getTurn().equals("C")) {
                    try {
                        resource.wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                if (resource.getCounter() > 9)break;

                System.out.println(resource.getCounter());
                resource.incrementCounter();
                resource.setTurn("B");
                resource.notifyAll();
            }
        }
    }
}*/
class ThreadC implements Runnable {
    private Resource resource;

    ThreadC(Resource resource) {
        this.resource = resource;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (resource) {
                while (!resource.getTurn().equals("C")) {
                    try { resource.wait(); } catch (InterruptedException e) {}
                }
                if (resource.getCounter() > 9) break;
                System.out.print(resource.getCounter());
                resource.incrementCounter();
                resource.setTurn("A");
                resource.notifyAll();
            }
        }
    }
}
