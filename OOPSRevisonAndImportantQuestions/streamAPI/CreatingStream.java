package OOPSRevisonAndImportantQuestions.streamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class CreatingStream {

    /**
     * Creating stream from a Collection or a Iterator
     */
    public void  fromCollectionOrIterator(){

    }

    /**
     * Creating an empty stream
     */
    public void creatingEmptyStream(){
    Stream<String> empty = Stream.empty();
        List<String> strings  = empty.toList();
        System.out.println(" list = "+ strings);
    }

    /**
     * Creating Stream from varagr or an Array
     */
    public void fromVarargOrArray(){
        Stream<Integer> intStream = Stream.of(1,2,3);
        List<Integer> ints = intStream.toList();
        System.out.println("ints = " + ints);

        String[] strArray = {"One","Two","Three"};
        Stream<String>stringStream = Arrays.stream(strArray);
        List<String> strList = stringStream.toList();
        System.out.println(" Strings are = "+strList);

    }

    /**
     * Creating a stream from a supplier using a generate method
     */
    public void creatingStreamFromSupplier(){
        Stream<String> generated = Stream.generate(() -> "+");
        List<String> strList = generated.limit(5).toList();
        System.out.println("string list using Supplier and generate Method = "+strList);
    }

    /**
     * Creating a stream from Unary Operator and a seed
     */
    public void createStreamFromUnaryOperatorAndASeed(){
        Stream<String> iterated = Stream.iterate("+" , s -> s + "+");
        iterated.limit(5).forEach(System.out::println);

    }

    public void CreateStreamUsingPredicate(){
        Stream<String> iterated = Stream.iterate("+", s -> s.length() <= 5, s ->s + "+");
        iterated.forEach(System.out::println);
    }


    /**
     * Creating a stream from the Range of Numbers
     */
    public void creatingStreamFromRangeOfNumbers(){
        String[] letters = {"A","B","C","D"};

        List<String> listLetters = IntStream.range(0,10)
                .mapToObj(index -> letters[index % letters.length])
                .collect(Collectors.toList());

        System.out.println("List letters = " + listLetters);
    }

    /**
     * Creating Stream from characters of a String
     * using toString() factory method of Character
     */
    public void CreatingStreamFromCharctersOfString(){
    String sentence = "Hello Duke";
    List<String> letters = sentence.chars().mapToObj(Character ::toString).toList();

        System.out.println("letters = " + letters);
    }


    /**
     * creating stream from a Regular expression
     * using Pattern
     * @param args
     */
    public void creatingStreamFromRegularExpression(){
        String sentence = "For there is god news yet to hear and first things to be seen ";
        Pattern pattern = Pattern.compile(" ");
        Stream<String> stream = pattern.splitAsStream(sentence);
        List<String>words = stream.toList();
        System.out.println("Words = "+ words);
    }

    /**
     * Creating Stream with a Builder Pattern
     */
    public void CreatingStreamWithABuilderPattern(){
        Stream.Builder<String> builder = Stream.<String>builder();
        builder.add("One").add("two").add("three").add("four");

        Stream<String> stringStream = builder.build();
        List<String> stringList = stringStream.toList();

        System.out.println(" String list = " + stringList);
    }
    public static void main(String[] args) {

        CreatingStream cs = new CreatingStream();
        cs.creatingEmptyStream();

        cs.creatingStreamFromSupplier();
    }
}
