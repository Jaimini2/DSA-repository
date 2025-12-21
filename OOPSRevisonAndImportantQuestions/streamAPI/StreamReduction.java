package OOPSRevisonAndImportantQuestions.streamAPI;

import java.util.List;
import java.util.function.BinaryOperator;

public class StreamReduction {

    /**
     * Using binary operator to Reduce a stream
     */
    public void usingBinaryOperatorToReduceAStream(){
        List<Integer> intListe = List.of(1,2,3,4,5);

        BinaryOperator<Integer> bn = (a,b) -> a + b;

        int sum = intListe.get(0);
        for (int i = 1 ; i < intListe.size();i++){
            sum += bn.apply(sum,intListe.get(i));
        }

        System.out.println("sum  = " + sum);
    }

    /**
     * Using binary operator with Max To reduce a stream
     * To see that we can also operator only on  the binary code as well
     */
    public void usingBinaryOperatorWithMaxToReduceStream(){
        List<Integer> ints = List.of(1,5,4,6,7,8);

        BinaryOperator<Integer> bn = (a,b) -> a > b ? a : b ;
        int results = ints.get(0);

        for (int i = 1; i < ints.size();i++){
            results = bn.apply(results,ints.get(i));
        }

        System.out.println("ints = " + ints);
    }

    /**
     * Binary operator that can be used in parallel
     */
    public void usingBinaryOperatorToBeUsedInParallel(){
        List<Integer> list1 = List.of(1,5,7,9);
        List<Integer> list2 = List.of(2,3,6,8);

        BinaryOperator<Integer> bin = (a,b) -> a + b;
        int result1 = reduce(list1,bin);
        int result2 = reduce(list2,bin);

        int result = bin.apply(result1,result2);

        System.out.println("Final result of parallel sum operation = "+ result);
    }

    int reduce(List<Integer> ints, BinaryOperator<Integer> operator){
        int result = ints.get(0);
        for (int i = 1; i < ints.size();i++){
            result = operator.apply(result,ints.get(i));
        }
        return result;
    }

    public static void main(String[] args) {
        StreamReduction str = new StreamReduction();

        str.usingBinaryOperatorToBeUsedInParallel();

    }
}
