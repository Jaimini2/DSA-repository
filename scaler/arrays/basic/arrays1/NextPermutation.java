package scaler.arrays.basic.arrays1;

import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;


/**
 * Q4)
 * Given an array Arr[] of integers, rearrange the numbers of the given array into the lexicographically next greater permutation of numbers.
 * If such an arrangement is not possible, it must rearrange to the lowest possible order (i.e., sorted in ascending order).
 */
public class NextPermutation {

    public int [] solve(int[] arr){

        int idx = -1;
        int n = arr.length;
        //find the first non leader index from the right

        for (int i =n-1; i > 0; i--){
            if(arr[i-1] < arr[i]){
                idx = i-1;
                break;
            }

        }

        if(idx == -1) {
            return arr;
        }

        int nextLargeValue = Integer.MAX_VALUE;
        int nextLargerIdx = n-1;
        for (int i = n-1; i > idx;i--){
           if(arr[i] > arr[idx] && arr[i] < nextLargeValue){
               nextLargeValue = arr[i];
               nextLargerIdx = i;
           }
        }

       swap(arr, idx, nextLargerIdx);

        reverse(arr,idx+1);

        return arr;
    }

    private void reverse(int[] arr, int start) {
        int end = arr.length - 1;
        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }


    private void swap(int[] arr, int idx, int nextLargerIdx) {

        int temp = arr[nextLargerIdx];
        arr[nextLargerIdx] = arr[idx];
        arr[idx] = temp;
    }

    public static void main(String[] args) {

        int arr[] = {2, 1, 6,5,4,3};

        NextPermutation np = new NextPermutation();

       int [] ans =  np.solve(arr);

        Arrays.stream(ans).forEach(a -> System.out.print(a + " ,"));

    }
}
