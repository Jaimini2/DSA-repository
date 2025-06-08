package DailyRevision.normalPatterns;

public class DiamondInaBox implements Runnable{

    public void display(int num) throws InterruptedException {

      /*  //upper part
        generateUpperPart(num);

        //lower part
        generateLowerPart(num);*/

        while (true){

            generateUpperPart(num);
            Thread.sleep(200);

            generateLowerPart(num);
            Thread.sleep(200);
        }




        //main code
//upper part
     /*   for (int i =0 ; i < num;i++){
            for (int j = num; j > i;j--){
                System.out.print("*");
            }

            for (int k = num-i;k <num;k++){
                System.out.print(" ");
            }

            for (int l = 1;l <= i;l++){
                System.out.print(" ");
            }

            for (int m = i; m < num;m++){
                System.out.print("*");
            }
            System.out.println();
        }

        //lower part
        for (int i =0 ; i < num;i++){
            for (int j = 0; j <= i;j++){
                System.out.print("*");
            }

            for (int k = i+1;k <num;k++){
                System.out.print(" ");
            }

            for (int l = num-1;l > i;l--){
                System.out.print(" ");
            }

            for (int m = num-i; m <= num;m++){
                System.out.print("*");
            }
            System.out.println();
        }*/

    }

    private void generateLowerPart(int num) {

        for (int i =0 ; i < num;i++){
            for (int j = 0; j <= i;j++){
                System.out.print("*");
            }

            for (int k = i+1;k <num;k++){
                System.out.print(" ");
            }

            for (int l = num-1;l > i;l--){
                System.out.print(" ");
            }

            for (int m = num-i; m <= num;m++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    private void generateUpperPart(int num) {
        for (int i =0 ; i < num;i++){
            for (int j = num; j > i;j--){
                System.out.print("*");
            }

            for (int k = num-i;k <num;k++){
                System.out.print(" ");
            }

            for (int l = 1;l <= i;l++){
                System.out.print(" ");
            }

            for (int m = i; m < num;m++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        DiamondInaBox db = new DiamondInaBox();

      //  db.display(5);
        new Thread(db).start();
    }

    @Override
    public void run() {
        try {

           display(5);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
