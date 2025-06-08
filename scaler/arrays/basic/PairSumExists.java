package scaler.arrays.basic;

import java.util.HashSet;

public class PairSumExists {

    public boolean solve(int[] A,int B){
        HashSet<Integer> hs = new HashSet<>();

        if(A.length == 1){
            return B == A[0] ? true : false;
        }

        for (int i =0 ; i < A.length;i++){

            if(hs.contains(B - A[i])){
                return true;
            }else{
                hs.add(A[i]);
            }
        }

        return false;
    }


    public static void main(String[] args) {

        int A[] = {2,6,5,8,11};
        int B = 14;

        PairSumExists ps = new PairSumExists();
        System.out.println(ps.solve(A,B));


    }
}
