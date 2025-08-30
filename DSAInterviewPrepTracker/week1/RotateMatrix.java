package DSAInterviewPrepTracker.week1;

/**
 * Q7) Rotate Matrix
 */
public class RotateMatrix {
    public int[][] rotate(int[][] matrix) {
        int m = matrix.length;
        int n = matrix.length;

        for (int i = 0; i < m; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        for (int i = 0; i < m; i++) {
            int end = n - 1;
            for (int j = 0; j < n; j++) {
                if (j < end) {
                    int temp = matrix[i][j];
                    matrix[i][j] = matrix[i][end];
                    matrix[i][end] = temp;
                    end--;
                }
            }
        }

        return matrix;
    }

    public static void main(String[] args) {
        RotateMatrix rm = new RotateMatrix();

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int[][] ans = rm.rotate(matrix);

        for (int i [] : ans){
            for (int j : i){
                System.out.print(j);
            }
            System.out.println();
        }

    }
}
