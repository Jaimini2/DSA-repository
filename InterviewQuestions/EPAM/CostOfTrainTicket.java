package InterviewQuestions.EPAM;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/**
 * Given a list of travel days and costs for three ticket options (1-day, 7-day, 30-day passes),
 * determine the minimum amount needed to cover all travel days.
 */
public class CostOfTrainTicket {

   /* public int minCosts(int[] days,int[] costs){
        HashSet<Integer> travelDays = new HashSet<>();
        for (int day: days){
            travelDays.add(day);
        }

        Map<Integer,Integer> memo = new HashMap<>();
        return dp(1,travelDays,costs,memo);
    }*/

   /* private int dp(int day, HashSet<Integer> travelDays, int[] costs, Map<Integer, Integer> memo) {
        if (day > 365){
            return 0;
        }
        if (memo.containsKey(day)){
            return dp(day + 1,travelDays,costs,memo);
        }

        int cost1= costs[0] + dp(day + 1,travelDays,costs,memo);
        int cost7 = costs[1] + dp(day + 7,travelDays,costs,memo);
        int cost30 = costs[2] + dp(day + 30,travelDays,costs,memo);

        int minCost = Math.min(cost1,Math.min(cost7,cost30));

        memo.put(day,minCost);
        return minCost;
    }*/

    public int minCosts(int[] days,int[] costs){

        HashSet<Integer> travelDays = new HashSet<>();
        Arrays.stream(days).forEach(p -> travelDays.add(p));

        Map<Integer,Integer> memo = new HashMap<>();
        int minCost = 0;
        return dp(1,travelDays,memo,costs);
    }

    private int dp(int day, HashSet<Integer> travelDays, Map<Integer, Integer> memo, int[] costs) {
        if(day > 365){
            return 0;
        }

        //if already computed then do not comput it again
        if(memo.containsKey(day)){
            return memo.get(day);
        }

        //skip non travel days
        if(!travelDays.contains(day)){
            return dp(day + 1,travelDays,memo,costs);
        }

        int minCost1 = costs[0] + dp(day + 1,travelDays,memo,costs);
        int minCost7 = costs[1] + dp(day + 7,travelDays,memo,costs);
        int minCost30 = costs[2] + dp(day + 30,travelDays,memo,costs);

        int minCost = Math.min(minCost30 , Math.min(minCost1,minCost7));
        //store computed results
        memo.put(day,minCost);
        return minCost;

    }

    public static void main(String[] args) {
        int[] days = {1, 4, 6, 7, 8, 20};
        int[] costs = {2, 7, 15};

        CostOfTrainTicket ct = new CostOfTrainTicket();
        System.out.println("Minimum cost (Memoization): " + ct.minCosts(days, costs));
    }
}
