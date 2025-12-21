package OOPSRevisonAndImportantQuestions.streamAPI.collectors;

import OOPSRevisonAndImportantQuestions.streamAPI.CharacterisiticsOfAStream;

import java.io.PrintStream;
import java.util.*;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.ObjIntConsumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class CollectingExample {

    PrintStream io = System.out;

    public void countingUsingCollectrs() {
        Collection<String> strings = List.of("One", "Two", "Three");
        long count = strings.stream().count();

        long countUsingCollector = strings.stream().collect(Collectors.counting());

        io.println("Count = " + count);
        io.println("count using collector = " + countUsingCollector);
    }

    public void collectingInAStringOfCharacters() {
        String joined = IntStream.range(0, 10).boxed().map(Object::toString).collect(Collectors.joining());
        System.out.println("joined = " + joined);


        String joinedUsingSeparator = IntStream.range(0, 10).boxed().map(Object::toString).collect(Collectors.joining(","));
        io.println("joined using separator  = " + joinedUsingSeparator);
    }

    public void joinedUsingSeparatorPrefixAndPostfix() {
        String joined =
                IntStream.range(0, 10)
                        .boxed()
                        .map(Object::toString)
                        .collect(Collectors.joining(", ", "{", "}"));

        io.println("joined = " + joined);
    }

    public void partitioningElementsWithAPredicate() {
        Collection<String> strings =
                List.of("one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
                        "ten", "eleven", "twelve");

        Map<Boolean, List<String>> map = strings.stream().collect(Collectors.partitioningBy(s -> s.length() > 3));

        map.forEach((key, value) -> value.forEach(v -> io.println(v)));

    }

    public void groupingElementsInAMap() {
        Collection<String> strings =
                List.of("one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
                        "ten", "eleven", "twelve");

        Map<Integer, List<String>> map = strings.stream().collect(Collectors.groupingBy(String::length));

        map.forEach((k, v) -> io.println(k + " : " + v));
    }

    public void postProcessingTheValuesCreatedByGroupingBy() {
        Collection<String> strings =
                List.of("one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
                        "ten", "eleven", "twelve");

        Map<Integer, Long> map = strings.stream().collect(Collectors.groupingBy(String::length, Collectors.counting()));

        map.forEach((k, v) -> io.println(k + " : " + v));
    }

    public void joiningTheListOfValues() {
        Collection<String> strings =
                List.of("one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
                        "ten", "eleven", "twelve");

        Map<Integer, String> map = strings.stream().collect(Collectors.groupingBy(String::length, Collectors.joining(",")));

        map.forEach((k, v) -> io.println(k + " : " + v));

    }

    public void collectingInAMapWithToMap() {

        List<User> users = List.of(new User(1L, "Jaimini"), new User(2L, "Amoli"), new User(3L, "Bhai"), new User(4L, "Bhabhi"));

        Map<Long, User> userCache = users.stream().collect(Collectors.toMap(User::id, Function.identity()));

        io.println("Map size = " + userCache.size());

        io.println("Keys = " + userCache.keySet());

        io.println("Values = " + userCache.values());

    }

    public void collectingWithToMapForConflictingValues() {
        Collection<String> strings =
                List.of("one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
                        "ten", "eleven", "twelve");

        Map<Integer, String> map = strings.stream().collect(Collectors.toMap(String::length, element -> element,
                (element1, element2) -> element1 + " ," + element2));

        map.forEach((k, v) -> io.println(k + ": " + v));
    }

    public void extractingMaxFromHistogram() {
        Collection<String> strings =
                List.of("one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
                        "ten", "eleven", "twelve");

        Map<Integer, Long> histogram = strings.stream().collect(Collectors.groupingBy(String::length, Collectors.counting()));

        histogram.forEach((k, v) -> io.println(k + " :  " + v));

        Map.Entry<Integer, Long> maxValue = histogram
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .orElseThrow();

        io.println("Max value = " + maxValue);
    }

    public void extractingMaxFromHistogramUsingRecord() {
        Collection<String> strings =
                List.of("one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
                        "ten", "eleven", "twelve");

        Map<Integer, Long> histogram = strings
                .stream()
                .collect(Collectors.groupingBy(String::length, Collectors.counting()));

        NumberOfLength maxNumberOfLength = histogram
                .entrySet()
                .stream()
                .map(NumberOfLength::fromEntry)
                .max(NumberOfLength.comparingByLength())
                .orElseThrow();

        io.println("Max number of lentgh = " + maxNumberOfLength);
    }

    public void mappingWithACollector(){
        Collection<String> strings =
                List.of("one", "two", "three", "four", "five", "six", "seven", "eight", "nine",
                        "ten", "eleven", "twelve");


        List<String> result = strings
                .stream()
                .collect(Collectors
                        .mapping(String::toUpperCase,Collectors.toList()));

        io.println("result = " + result);
    }

    public void invertHistogramUsingGroupingBy(){
        Collection<String> strings =
                List.of("two", "three", "four", "five", "six", "seven", "eight", "nine",
                        "ten", "eleven", "twelve");

        //creating a map of
        Map<Integer,Long> histogram = strings
                .stream()
                .collect(Collectors.groupingBy(String::length,Collectors.counting()));

        var map = histogram
                .entrySet()
                .stream()
                .map(NumberOfLength::fromEntry)
                .collect(Collectors.groupingBy(NumberOfLength::number));

        System.out.println("The key of this map is the number of time each length is present in the original stream. " +
                "It is the number conponent of the NumberOfLength record , that is a Long " +
                ".The values are the lists of NumberOfLength object . The exact type of this map is  Map<Long,NumberOfLength>");
        map.forEach((k,v) -> io.println(k + ": "+v));


        System.out.println("The below map is of Type : Map<Long,List<Intger>> which is exactly what we need ");
        var map2 = histogram
                .entrySet()
                .stream()
                .map(NumberOfLength::fromEntry)
                .collect(Collectors.groupingBy(NumberOfLength::number
                ,Collectors.mapping(NumberOfLength::length,Collectors.toList())));

        map2.forEach((k,v) -> io.println(k + " : " + v));
    }

    public void invertHistogramUsingGroupingByAndFindMax() {
        Collection<String> strings =
                List.of("two", "three", "four", "five", "six", "seven", "eight", "nine",
                        "ten", "eleven", "twelve");


        Map<Integer, Long> histogram = strings
                .stream()
                .collect(Collectors.groupingBy(String::length,Collectors.counting()));

        var map = histogram
                .entrySet()
                .stream()
                .map(NumberOfLength::fromEntry)
                .collect(Collectors.groupingBy(NumberOfLength::number
                ,Collectors.mapping(NumberOfLength::length,Collectors.toList())));

      Map.Entry<Long,List<Integer>> result = map
              .entrySet()
                      .stream()
                              .max(Map.Entry.comparingByKey())
                                      .orElseThrow();

        io.println("result = " + result);
    }

    public void collectingPrimitiveTypesInACollection(){
        Supplier<List<Integer>> supplier = ArrayList::new;
        ObjIntConsumer<List<Integer>> consumer = Collection::add;
        BiConsumer<List<Integer>,List<Integer>> combiner = Collection::addAll;

        List<Integer> collect = IntStream.range(0,10).collect(supplier,consumer,combiner);

        io.println("Collect = " + collect);
    }

    public void usingCollectingAndThen(){
        Collection<String> strings =
                List.of("two", "three", "four", "five", "six", "seven", "eight", "nine",
                        "ten", "eleven", "twelve");

        Function<Map<Integer,Long>,Map.Entry<Integer,Long>> finisher =
                map -> map
                        .entrySet()
                        .stream()
                        .max(Map.Entry.comparingByValue())
                        .orElseThrow();


        Map.Entry<Integer, Long> maxValue = strings
                .stream()
                .collect(
                        Collectors.collectingAndThen(
                                Collectors
                                        .groupingBy(String::length,
                                                Collectors.counting()),
                                finisher
                        )
                );

    }

    public static int findMinCost(int[][]costs , int x,int y){
        int m = costs.length;
        int n = costs[0].length;

        //handle out of bounds condition
        if (x>= m || y >= n){
            return Integer.MAX_VALUE;
        }

        //base condition
        if (x == n-1 || y == m-1){
            return costs[x][y];
        }

        //recurrsively calcluate min cost
        return costs[x][y] + Math.min(findMinCost(costs,x,y),Math.min(
                findMinCost(costs,x-1,y),findMinCost(costs,x,y-1)));


    }


    public void usingTeeing(){

        List<Vehicle> vehicles = List.of(
                new Car(Color.BLUE,Engine.ELECTRIC,Drive.WD2,4),
                new Car(Color.GREEN,Engine.HYBRID,Drive.WD4,5),
                new Truck(Engine.GAS,Drive.WD4,12_000),
                new Truck(Engine.GAS,Drive.WD4,16_000)
        );

        List<Vehicle> electricVehicles = vehicles
                .stream()
                .collect(Collectors.teeing(
                   Collectors.filtering( vehicle ->vehicle instanceof Car car && car.engine() == Engine.ELECTRIC,
                        Collectors.toList()),
                        Collectors.filtering(vehicle -> vehicle instanceof Truck truck && truck.engine() == Engine.ELECTRIC,
                        Collectors.toList()),
                        (c,t) ->
                        {
                            c.addAll(t);
                            return c;
                        }
                ));

        io.println("Electric vehicles = " + electricVehicles);
    }



    public static void main(String[] args) {

        CollectingExample ce = new CollectingExample();
        ce.countingUsingCollectrs();

        CharacterisiticsOfAStream.displayLines();

        System.out.println("Grouping  elements  in a Map");
        ce.groupingElementsInAMap();

        CharacterisiticsOfAStream.displayLines();

        System.out.println("Collecting elements in a map with TOMap");
        ce.collectingInAMapWithToMap();

        CharacterisiticsOfAStream.displayLines();

        System.out.println("Collecting elements in a map with TOMap for conflicting values");
        ce.collectingWithToMapForConflictingValues();

        CharacterisiticsOfAStream.displayLines();

        System.out.println("Extracting max from a Histogram using a Record ");
        ce.extractingMaxFromHistogramUsingRecord();

        CharacterisiticsOfAStream.displayLines();
        ce.invertHistogramUsingGroupingByAndFindMax();

        CharacterisiticsOfAStream.displayLines();
        ce.invertHistogramUsingGroupingBy();

        CharacterisiticsOfAStream.displayLines();
        System.out.println("Using CollectingAndThen :::::::::::");
        ce.usingCollectingAndThen();

        CharacterisiticsOfAStream.displayLines();
        System.out.println("--------------------Using teeing Operation-------------------");
        ce.usingTeeing();

    }
}
