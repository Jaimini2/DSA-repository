/*
package scaler.arrays.basic;


public class Costs {

    public void finsCosts(int[] costs, int[] days){

        int [] dp = new int[days.length + 1];
        int n  = days.length;

        dp[n] = calculateCosts(costs,days,n,dp);

    }

    private int calculateCosts(int[] costs, int[] days, int n, int[] dp) {

        if(n ==1){
            return n;
        }

        dp[n] = calculateCosts(costs,days - costs[costs.length-1]) + costs[]
    }

    public static void main(String[] args) {

    }
}
*/
