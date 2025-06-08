package DailyRevision.normalPatterns;

public class ReverseTriangle {

    public void solve(int num){
        for (int i = 0; i <= num; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }

            for (int k = num; k >= i; k--) {
                if (k == i) {
                    System.out.print("*");
                } else {
                    System.out.print("**");
                }

            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        ReverseTriangle rt = new ReverseTriangle();

        rt.solve(4);
    }

}
