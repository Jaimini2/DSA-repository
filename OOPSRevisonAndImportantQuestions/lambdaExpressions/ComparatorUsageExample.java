package OOPSRevisonAndImportantQuestions.lambdaExpressions;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

import static java.util.Comparator.naturalOrder;

/**
 * Using comparator in java 8 and above with lambdas
 */
public class ComparatorUsageExample {

    public void integerComparator(){
        Comparator<Integer> comp = (a1,a2) -> a1.compareTo(a2);

        //writing it using a bound method reference

        Comparator<Integer> comp2 = Integer::compare;
    }

    public void usingFactoryMethodToCreateComparator(){
        Function<String,Integer> func1 = String::length;

        Comparator<String> comp1 = (s1,s2) -> Integer.compare(func1.apply(s1),func1.apply(s2));


        //here we still need ot use the function inside the compare method , belwo is the facotry method provided by comparator
        Comparator<String> comp2 = Comparator.comparing(String :: length);

        List<String> stringList = Arrays.asList("Jai","Amo","Bhai","Mummy","Papa","Didi","Bhabhi");

        Function<String,Integer> longestString = s -> s.length();
        Comparator<String> compareLen = Comparator.comparing(String::length).reversed();
        Collections.sort(stringList,compareLen);

        stringList.forEach(System.out::println);

    }

    /**
     * Comparing using natural Order and reversed method
     * @param
     */

    public void comparingUsingNaturalOrder(){

        Comparator<String> byLengthThenAlphabetically =
                Comparator.comparing(String::length).thenComparing(naturalOrder());
        List<String> strings = Arrays.asList("one", "two", "three", "four", "five");
        strings.sort(byLengthThenAlphabetically);
        System.out.println(strings);
    }

    /**
     * Dealing with Null Values in comparator
     * @param
     */
    public void dealingWithNullValues(){
        Comparator<Integer> naturalOrder = Comparator.naturalOrder();

        Comparator<Integer> naturalOrderNullsLast =
                Comparator.nullsLast(naturalOrder());


        List<String> strings = Arrays.asList("one", null, "two", "three", null, null, "four", "five");

        Comparator<String> naturalNullsLast = Comparator.nullsLast(naturalOrder());

       strings.sort(naturalNullsLast);

       strings.forEach(s -> System.out.print(s + " ,"));

    }



    public static void main(String[] args) {
        ComparatorUsageExample cue = new ComparatorUsageExample();
        cue.usingFactoryMethodToCreateComparator();

        cue.comparingUsingNaturalOrder();

        cue.dealingWithNullValues();

    }
}
