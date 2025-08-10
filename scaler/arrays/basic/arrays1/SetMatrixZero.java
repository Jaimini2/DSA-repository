package scaler.arrays.basic.arrays1;

import java.util.Arrays;
import java.util.stream.Collectors;

/**
 * Q3) Problem Statement: Given a matrix if an element in the matrix is 0 then you will have to set
 * its entire column and row to 0 and then return the matrix.
 */
public class SetMatrixZero {

    public  void solve(int[][] arr){

        /**
         * Brute force approach
         */
        //update 0 to -1
        for (int i = 0 ; i < arr.length;i++){
            for (int j =0 ; j < arr[i].length;j++){
                if(arr[i][j] == 0){
                 arr[i][j] = -1;
                }
            }
        }

        for (int i = 0 ; i < arr.length;i++){
            for (int j =0 ; j < arr[i].length;j++){
                if(arr[i][j] == -1){
                    convertRow(arr,i);
                    converColumn(arr,j);
                }
            }
        }

        System.out.println("Updated data is ");

        for (int [] arr1 : arr){
            for (int a : arr1){
                System.out.print( a + " ,");
            }
            System.out.println();
        }

    }

    public void solveOptimally(int[][] arr){
        int [] row = new int[arr.length];

        int[] col = new int[arr[0].length];

        for (int i =0 ; i < arr.length;i++){
            for (int j =0 ; j < arr[i].length;j++){
                if (arr[i][j] == 0){
                    row[i] = -1;
                    col[j] = -1;
                }
            }
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (row[i] == -1) {
                    convertRow(arr, i);
                }
                if (col[j] == -1) {
                    converColumn(arr, j);
                }
            }

        }

        System.out.println("Updated data is ");

        for (int [] arr1 : arr){
            for (int a : arr1){
                System.out.print( a + " ,");
            }
            System.out.println();
        }


    }

    private void converColumn(int[][] arr, int col) {
        int i =0;
        while(i < arr.length){
            arr[i++][col] = 0;
        }
    }

    private void convertRow(int[][] arr, int row) {
        int j = 0;
        while(j < arr.length){
            arr[row][j++] = 0;
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };

        SetMatrixZero smz = new SetMatrixZero();

        smz.solveOptimally(matrix);
    }
}
