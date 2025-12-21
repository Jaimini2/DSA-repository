package OOPSRevisonAndImportantQuestions.streamAPI;

import java.io.PrintStream;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class CharacterisiticsOfAStream {


    public void orderedCharacteristicsOfAStream(){

        Predicate<Stream<?>> isOrdered = stream -> ((stream.spliterator().characteristics() & Spliterator.ORDERED) != 0);

        Stream<Integer> stream = List.of(1,2,3).stream();

        boolean ordered = isOrdered.test(stream);
        System.out.println("ordered = " + ordered);

    }


    public void sortedStreams(){
        Predicate<Stream<?>> isSorted = stream -> ((stream.spliterator().characteristics() & Spliterator.SORTED) != 0);

        Stream<Integer> stream = List.of(1,5,4,3).stream();

        boolean sorted = isSorted.test(stream);
        System.out.println("Is Sorted = "+sorted);

        PrintStream IO = System.out;
        List<String> strings = List.of("one", "two", "two", "three", "four", "five");
        IO.println("Is strings sorted? " + isSorted.test(strings.stream()));

        Stream<String> sortedStrings = strings.stream().sorted();
        IO.println("Is sortedStrings sorted? " + isSorted.test(sortedStrings));

        Stream<String> filtered = strings.stream().sorted().filter(s -> s.length() < 5);
        IO.println("Is filtered sorted? " + isSorted.test(filtered));

        Stream<Integer> lengths = strings.stream().sorted().filter(s -> s.length() < 5).map(String::length);
        IO.println("Is lengths sorted? " + isSorted.test(lengths));
    }

    /**
     * Notes : The distinct characteristics is kept when filtering a stream but lost whem mapping or flatmapping a stream
     */
    public void distinctStream(){
        Predicate<Stream<?>> isDistinct =
                stream -> ((stream.spliterator().characteristics() & Spliterator.DISTINCT) != 0) ;

        PrintStream IO = System.out;
        List<String> strings = List.of("one", "two", "two", "three", "four", "five");
        IO.println("Is strings distinct? " + isDistinct.test(strings.stream()));

        Stream<String> distinct = strings.stream().distinct();
        IO.println("Is distinct sorted? " + isDistinct.test(distinct));

        Stream<String> filtered = strings.stream().distinct().filter(s -> s.length() < 5);
        IO.println("Is filteredStrings sorted? " + isDistinct.test(filtered));

        Stream<Integer> lengths = strings.stream().distinct().filter(s -> s.length() < 5).map(String::length);
        IO.println("Is lengths sorted? " + isDistinct.test(lengths));
    }

    /**
     * NOte : A Non NUll is a stream that contains non null values
     *
     */
    public void nonNullStreams(){

        Predicate<Stream<?>> isNonNUll = stream -> ((stream.spliterator().characteristics() & Spliterator.NONNULL) != 0);

        Map<Integer,String> hashMap = new HashMap<>();


        PrintStream IO = System.out;
        Collection<String> values = hashMap.values();
        IO.println("Values from hashMap is non Null ? " + isNonNUll.test(values.stream()));

        Collection<String> queue = new ArrayDeque<String>();
        IO.println("Values from queue is non Null ? " + isNonNUll.test(queue.stream()));

    }

    public void sizedAndSubSizedStream(){
        Predicate<Stream<?>> isSized = stream -> ((stream.spliterator().characteristics() & Spliterator.SIZED) != 0);

        Predicate<Stream<?>> isSubSized = stream -> ((stream.spliterator().characteristics() & Spliterator.SUBSIZED) != 0);


        ArrayList<String> al = new ArrayList<>();
        al.add("One");
        al.add("Two");


        HashSet<String> hs = new HashSet<>();

        PrintStream IO = System.out;
        IO.println("Array list is sized ? "+  isSized.test(al.stream()));

        IO.println("Array list is  sub sized ? "+  isSubSized.test(al.stream()));

        IO.println("HashSet  is sized ? "+  isSized.test(hs.stream()));

        IO.println("HashSet  is  sub sized ? "+  isSubSized.test(hs.stream()));

    }

    public static void displayLines(){
        for (int i =0; i < 5;i++){
            System.out.println("--------------------------------------------------------------------");
        }
    }


    public static void main(String[] args) {

        CharacterisiticsOfAStream cs= new CharacterisiticsOfAStream();

        cs.orderedCharacteristicsOfAStream();

        displayLines();

        cs.sortedStreams();

        displayLines();

        cs.nonNullStreams();

        displayLines();

        cs.sizedAndSubSizedStream();
    }
}
