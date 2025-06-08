package DailyRevision.normalPatterns;

public class Triangle {

    public void display(int i){
        for (int j =0 ; j <= i; j ++){

            for (int k= i; k > j ; k--){
                System.out.print(" ");
            }

            for (int l = 0; l <= j ;l++){
                if(l == 0){
                    System.out.print("*");
                }else{
                    System.out.print("**");
                }

            }

            System.out.println();
        }

    }
    public static void main(String[] args) {
        int i = 5;

        Triangle t = new Triangle();
        t.display(i);
    }
}
