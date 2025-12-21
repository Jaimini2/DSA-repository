package OOPSRevisonAndImportantQuestions.streamAPI;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toList;

public class StreamExample {

    /**
     * mapping a stream to another stream
     * It should not do anything becasue we are not calling any terminal operation on it
     */
    public void mappingStreamToAnotherStream() {
        List<String> streams = List.of("One", "Two", "Three", "Four");

        Function<String, Integer> toLength = String::length;

        Stream<Integer> ints = streams.stream().map(toLength);

        System.out.println("Done Processing");
    }

    public void mappingStreamToAnotherWithTerminalOperator() {
        List<String> streams = List.of("One", "Two", "Three", "Four");

        //using toList() terminal Operator
        List<Integer> lengths = streams.stream().map(String::length).toList();

        IntSummaryStatistics intSummaryStatistics = streams.stream().mapToInt(String::length).summaryStatistics();

        System.out.println("stats = " + intSummaryStatistics);

        System.out.println("Length = " + lengths);
    }

    /**
     * using filter
     */

    public void filteringAStream() {
        List<String> strings = List.of("one", "two", "three", "four");

        long count = strings.stream().filter(p -> p.length() == 3).count();

        System.out.println("count = " + count);
    }

    /**
     * Flatmapping a Stream to handle 1:p Relations
     */
    public void flatMappingAStream(){

        City newYork= new City("New York", 8_258);
        City losAngeles = new City("Los Angeles", 3_821);
        Country usa = new Country("USA",List.of(newYork,losAngeles));

        City london = new City("London", 8_866);
        City manchester = new City("Manchester", 568);
        Country uk = new Country("United Kindgom", List.of(london, manchester));

        City paris = new City("Paris", 2_103);
        City marseille = new City("Marseille", 877);
        Country france = new Country("France", List.of(paris, marseille));

        List<Country> countries = List.of(usa, uk, france);

        int totalPopulation = countries.stream().flatMap(country ->
                country.cities().stream()).mapToInt(City::population).sum();

        //2nd way of writing code for flatMap
      /*  Stream<City> streams = countries.stream().flatMap(country -> {
            return country.cities().stream();
        });

       int totalPopulation2 =  streams.mapToInt(City -> City.population()).sum();*/


    }

    /**
     * USe case of Map Multi
     */
    public void mapMultiUseCase(){
        List<Integer> nums = List.of(1, 2, 3);

        List<Integer> result = nums.stream()
                .<Integer>mapMulti((num, consumer) -> {
                    consumer.accept(num);
                    consumer.accept(num * 10);
                })
                .collect(toList());

        result.forEach(System.out::println);

// Output: [1, 10, 2, 20, 3, 30]

    }

    /**
     * Use case of mapMulti 2
     */
    public void mapMultiUseCase2(){
            List<String> strings = List.of("1"," ","2","3","3","","4");

            List<Integer> ints = strings.stream().<Integer>
                    mapMulti(
                            (string,consumer) -> {
                                try{
                                    consumer.accept(Integer.parseInt(string));
                                }catch(NumberFormatException e){

                                }
                            }).toList();

            System.out.println("ints = " + ints);
    }

    /**
     * Using distinct
     */
    public void usingDistinct(){
        List<Integer> ints = List.of(1,2,3,4,5,5,5,8);

        List<Integer> distincts = ints.stream().distinct().toList();

        System.out.println("distinct list = " + distincts);

    }

    /**
     * Using sorted with Stream
     */

    public void usingSorted(){
        List<String> strings = List.of("One","Two","Three","Four");

        List<String> naturalSort = strings.stream().sorted().toList();

        System.out.println("Natural Sort = " + naturalSort);

        List<String> shortestFirst = strings.stream().sorted((a,b)-> {
            return a.length() - b.length();
        }).toList();



        System.out.println("Shortest first = " + shortestFirst);
    }

    public void limitingAndSKippingElementsofStream(){
        List<Integer> ints = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);

    List<Integer> result = ints.stream().skip(2).limit(5).toList();

        System.out.println("Result = " + result);
    }

    /**
     * COnsuming each element one by one
     */
    public void consumingEachElementOneByOne(){
        Stream<String> strings = Stream.of("One","Two","Three","Four","Five","Six");

       List<String> result  = new ArrayList<>();

               strings.filter(s -> s.length() == 3).
                map(String::toUpperCase).
                forEach(result::add);

        System.out.println("result = " + result);

    }


    public static void main(String[] args) {

        StreamExample ste = new StreamExample();

        ste.mappingStreamToAnotherStream();

        ste.mappingStreamToAnotherWithTerminalOperator();

        ste.mapMultiUseCase();

        ste.usingDistinct();

        ste.mapMultiUseCase2();

        System.out.println("----------------Using Sorted method for Stream API ---------");

        ste.usingSorted();

        ste.limitingAndSKippingElementsofStream();

        ste.consumingEachElementOneByOne();

    }
}
