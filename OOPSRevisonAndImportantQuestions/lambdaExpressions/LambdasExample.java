package OOPSRevisonAndImportantQuestions.lambdaExpressions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.function.*;

public class LambdasExample {


    /**
     * supplier example
     */
    public void supplierExample() {
        Random random = new Random(314L);
        Supplier<Integer> newRandom = () -> random.nextInt(10);

        for (int i = 0; i < 5; i++) {
            System.out.println(newRandom.get() + " ,");
        }
    }

    /**
     * Consumer example
     */

    public void usingConsumer() {
        Consumer<String> printer = s -> System.out.println(s);
        Random random = new Random(314L);

        Supplier<Integer> newRandom = () -> random.nextInt(10);

        for (int i = 0; i < 5; i++) {
            int nextRandom = newRandom.get();

            printer.accept("Next Random " + newRandom);
        }
    }

    /**
     * Using BiConsumer
     */
    public void biConsumerExample() {


        BiConsumer<Random,Integer> biConsumer = (a,b) -> {
            for (int i =0 ; i < b; i++){
                System.out.println("next Random = " + a.nextInt());
            }
        };

        biConsumer.accept(new Random(314L),5);
    }

    /**
     * Consumer Iterable combination
     * @param
     */

    public void passingConsumerToIterable(){
        Consumer<String> str = (s) -> System.out.println(s);

        List<String> strList = Arrays.asList("Jai","Mini","Amo","Li");

        strList.forEach(str);
    }

    public void usingPredicate(){

        Predicate<String> length3 = s -> s.length() == 3;
        String word = "..."; // any word
        boolean isOfLength3 = length3.test(word);
        System.out.println("Is of length 3? " + isOfLength3);
    }

    /**
     * Using Bi Predicate
     */
    public void usingBiPredicate(){

        BiPredicate<String,Integer> isOfLength = (word,length) -> word.length() == 4;

        String word = "..."; // really any word will do!
        int length = 3;
        boolean isWordOfLength3 = isOfLength.test(word, length);

    }

    public void usingPredicateinCallection(){
        List<String> immutableStrings =
                List.of("one", "two", "three", "four", "five");
        List<String> strings = new ArrayList<>(immutableStrings);
        Predicate<String> isEvenLength = s -> s.length() % 2 == 0;
        strings.removeIf(isEvenLength);
        System.out.println("strings = " + strings);

    }


    public void usingFunction(){
        Function<String, Integer> toLength = s -> s.length();

        String word = "Jaimini";

        int len = toLength.apply(word);
        System.out.println(len);
    }

    /**
     * Passing a Unary Operator in a list
     */
    public void usingUnaryOperatorinAList(){
        List<String> strings = Arrays.asList("One","Two","Three");
        UnaryOperator<String> toUpperCase = s -> s.toUpperCase();
        strings.replaceAll(toUpperCase);
       strings.forEach(System.out::println);
    }

    public static void main(String[] args) {

        LambdasExample le = new LambdasExample();
        le.supplierExample();

        le.usingFunction();

        le.usingUnaryOperatorinAList();

        le.biConsumerExample();
    }
}
