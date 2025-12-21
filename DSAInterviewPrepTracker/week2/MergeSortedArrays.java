package DSAInterviewPrepTracker.week2;

import java.util.Arrays;

/**
 * Q8) Revision Merge Sorted Arrays
 * niput: arr1[] = [1, 3, 4, 5], arr2[] = [2, 4, 6, 8]
 */
public class MergeSortedArrays {

    public static int[] mergeArr(int a[], int b[]) {

        int temp[] = new int[a.length + b.length];
        int i = 0 ;
        int j =0 ;
        int k = 0;

        while (i < a.length && j < b.length){
            if (a[i] < b[j]){
                temp[k] = a[i];
                i++;
            }else if(a[i] >= b[j]){
                temp[k] = b[j];
                j++;
            }
            k++;
        }

        if (i == a.length){
            while( j != b.length){
                temp[k] = b[j];
                k++;
                j++;
            }
        }else if(j == b.length){
            while (i != a.length){
                temp[k] = a[i];
                k++;
                i++;
            }
        }

        return temp;
    }


    public static void main(String[] args) {

        int a[] = new int[]{1, 3, 4, 5};
        int b[] = new int[]{2, 4, 6, 8};

        int ans[] = mergeArr(a, b);

        Arrays.stream(ans).forEach( i -> System.out.print(i + " ,"));
    }
}
