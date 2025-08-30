package DSAInterviewPrepTracker.week1;

/**
 * Q6) Anti Diagonals
 * Give a N * N square matrix A, return an array of its anti-diagonals. Look at the example for more details.
 */
public class AntiDiagonals {

    public int[][] diagonal(int[][] A) {
        int n = A.length;
        int[][] finalArray = new int[(2 * A.length) - 1][A.length];
        int z = 0;
        for (int i = 0; i < A.length; i++) {
            int x = 0;
            int y = i;
            int[] a = new int[A.length];
            while( x < n && y>=0){
                a[x] = A[x][y];
                x++;
                y--;
            }
            while(x < n){
                a[x] = 0;
                x++;
            }
            finalArray[z++]=a;
        }

        for(int i = 1; i < n;i++){
            int x = i;
            int y = n-1;
            int[] a = new int[A.length];
            int count = 0;
            while(x < n && y >=0){
                a[count++]= A[x][y];
                x++;
                y--;
            }
            // while(y > 0){
            //     a[y] = 0;
            //     y--;
            // }
            finalArray[z++] = a;
        }

        return finalArray;
    }

    public static void main(String[] args) {
        AntiDiagonals ad = new AntiDiagonals();

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };


        int[][] ans =   ad.diagonal(matrix);

      for (int i [] : ans){
          for (int j : i){
              System.out.print(j);
          }
          System.out.println();
      }
    }
}
