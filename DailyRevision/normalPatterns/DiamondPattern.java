package DailyRevision.normalPatterns;

public class DiamondPattern {

    public void display(int num) {
        //upper part
        for (int j = 0; j <= num; j++) {

            for (int k = num; k > j; k--) {
                System.out.print(" ");
            }

            for (int l = 0; l <= j; l++) {
                if (l == 0) {
                    System.out.print("*");
                } else {
                    System.out.print("**");
                }

            }

            System.out.println();
        }

        //lower part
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

        DiamondPattern dp = new DiamondPattern();
        dp.display(5);

    }
}
