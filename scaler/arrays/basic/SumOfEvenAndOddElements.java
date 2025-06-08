package scaler.arrays.basic;

/**
 * Q2) find sum of even and odd index  elements
 */
public class SumOfEvenAndOddElements {

    public void sumEvenOdd(int[] A){
        int evenInd  = 0;
        int oddIndex = 0;

        if(A.length == 1){
            System.out.println("sum of even Elements are : " + A[evenInd]);
            return;
        }
        for (int i =1 ; i <= A.length;i++){
           if((i-1) % 2 != 0){
               oddIndex += A[i-1];
           }else{
               evenInd += A[i-1];
           }
        }

        System.out.println("Sum of even Elements are : " + evenInd);
        System.out.println("Sum of Odd Elements are : " + oddIndex);
    }

    public static void main(String[] args) {
        SumOfEvenAndOddElements sm = new SumOfEvenAndOddElements();
        int [] A = { 1, 2, 3, 4, 5, 6 };

        sm.sumEvenOdd(A);

    }
}
