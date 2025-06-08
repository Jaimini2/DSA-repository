package scaler.arrays.basic;


import java.util.*;
import java.util.stream.Collectors;

/*
Q1) find 3 max and min elements from the array using java streams

min three elements
a) [5,6,3,7,8,3,1,9] -> [1,3,3]

min three unique elements
b) [5,6,3,7,8,3,1,9] -> [1,3,5]

max three elements
c) [5,6,3,7,8,3,1,9] -> [9,8,7]

 */
public class Question2 {

    public List<Integer> find3Min(ArrayList<Integer> A){
        List<Integer> a1 = (List<Integer>) A.stream().sorted().limit(3).collect(Collectors.toList());
        return a1;
    }

    public List<Integer> find3Max(ArrayList<Integer> A){

        Collections.sort(A,(a,b) ->{
           return  b - a;
        });

        List<Integer> a1 = (List<Integer>) A.stream().limit(3).collect(Collectors.toList());
        return a1;
    }


    public List<Integer> find3MinUnique(ArrayList<Integer> A){
        List<Integer> a1 = (List<Integer>) A.stream().sorted().distinct().limit(3).collect(Collectors.toList());
        return a1;
    }

    public static void main(String[] args) {
        Question2 q= new Question2();
       Integer [] A = {5,6,3,7,8,3,1,9};

       ArrayList<Integer> a1 = new ArrayList<>(Arrays.asList(A));
        List<Integer> ans = q.find3Min(a1);

        List<Integer> ans2 = q.find3MinUnique(a1);

        List<Integer> ans3 = q.find3Max(a1);

        for (Integer a : ans3){
            System.out.println(a);
        }

    }
}
