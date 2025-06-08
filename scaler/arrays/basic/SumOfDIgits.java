package scaler.arrays.basic;

public class SumOfDIgits {

    int ans = 0;
    public int printSum(int n){
        if(n < 10){
            return n;
        }
        int rem = n%10;
        int num = n/10;
      //  ans += rem;
       return printSum(num) + rem;

    }


    public static void main(String[] args) {
        SumOfDIgits sd = new SumOfDIgits();
        System.out.println(sd.printSum(4560));
    }
}
