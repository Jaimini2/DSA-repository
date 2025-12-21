package OOPSRevisonAndImportantQuestions.streamAPI;

import java.io.IOException;
import java.io.OutputStream;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Ways of Collecting Stream Elements
 */
public class CollectingStream {

    /**
     * collecting in a Plain ArrayList
     */
    public void collectingInAPlainArrayList(){
        Stream<String> strings = Stream.of("One","Two","Three","Four");

        List<String> result = strings.filter(s -> s.length() == 3)
                .map(String::toUpperCase).collect(Collectors.toList());

        System.out.println("Result = "+result);
    }

    /**
     * Collecting in an ArrayList when the amount of elements your stream will produce is known
     * @param
     */

    public void collectingInArrayList(){
        Stream<Integer> ints = IntStream.range(0,10_000).boxed();
        List<String> result = ints.map(i -> Integer.toString(i)).collect(Collectors.toCollection(()-> new ArrayList<>(10_000)));
        System.out.println("reult = " + result.size());
    }

    /**
     * Collecting in an Immutable list
     * @param
     */
    public void collectingInImmutableList(){
        Stream<String> strings = Stream.of("One","Two","Three","Four");
        List<String> result = strings.filter(s -> s.length() == 3).map(String::toUpperCase)
                .collect(Collectors.toUnmodifiableList());
        System.out.println("result = " + result);
    }

    public void collectingInACollection(){
        Stream<String> strings = Stream.of("One","Two","Three","Four");
        List<String> results = strings.filter(s -> s.length() == 3).map(String::toUpperCase)
                .collect(Collectors.toCollection(LinkedList::new));

        System.out.println("Class of result = " + results.getClass());
        System.out.println("Result = " + results);
    }


    public void collectingInASet(){
        Stream<String> strings = Stream.of("one", "two", "three", "four");
        Set<String> result =
                strings.filter(s -> s.length() == 3)
                        .map(String::toUpperCase)
                        .collect(Collectors.toSet());
        System.out.println("Class of result = " + result.getClass());
        System.out.println("result = " + result);
    }

    public void collectingInAnArray() {
        Stream<String> strings = Stream.of("one", "two", "three", "four");
        String[] result = strings.filter(s -> s.length() == 3).map(String::toUpperCase)
                .toArray(String[]::new);

        System.out.println("result = " + Arrays.toString(result));

    }

    public void extractingMax(){
        Stream<String> strings = Stream.of("one", "two", "three", "four");
        String  result = strings.max(Comparator.comparing(String::length)).orElseThrow();
        java.io.PrintStream IO = System.out;
        IO.println("result = " + result);

    }
    public static void main(String[] args) {
        CollectingStream cs = new CollectingStream();

        cs.collectingInACollection();

        cs.extractingMax();

    }
}
