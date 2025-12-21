package OOPSRevisonAndImportantQuestions.multithreading.barclaysQuestion;

/*public class ThreadB implements Runnable{

    private Resource resource;

    ThreadB(Resource resource){
        this.resource = resource;
    }

    @Override
    public void run() {

        synchronized (resource){
            while (!resource.getTurn().equals("B")){
                try{
                    resource.wait();
                }catch (InterruptedException e){

                }
            }
            System.out.println(0);
            if (resource.getCounter() %2 == 0){
                resource.setTurn("A");
            }else{
                resource.setTurn("C");
            }
            resource.notifyAll();
        }
    }
}*/
class ThreadB implements Runnable {
    private Resource resource;

    ThreadB(Resource resource) {
        this.resource = resource;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (resource) {
                while (!resource.getTurn().equals("B")) {
                    try {
                        resource.wait();
                    } catch (InterruptedException e) {
                    }
                }
                if (resource.getCounter()> 9) break;
                System.out.print(0);
                if (resource.getCounter() %2 == 0){
                    resource.setTurn("A");
                }else{
                    resource.setTurn("C");
                }
                resource.notifyAll();
            }
        }
    }
}
