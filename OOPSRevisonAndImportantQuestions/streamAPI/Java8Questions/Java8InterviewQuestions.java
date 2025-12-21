package OOPSRevisonAndImportantQuestions.streamAPI.Java8Questions;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static java.util.Arrays.stream;

public class Java8InterviewQuestions {

    /**
     * Q1> Separate odd and even Numbers
     */
    public static void separateOddAndEvenNumbers(){
            int[] a = {1,2,3,4,5,6,7,8,9,10};

      Map<Boolean, List<Integer>> map = Arrays.stream(a).boxed().collect(Collectors.partitioningBy( i-> i%2 == 0));

      map.forEach((k,v) -> {
          System.out.println(k + " key " + v + "Value ");
        });
    }


    /**
     * Q2> frequency of each character in a String
     */
    public static void frequencyOfEachCharacterInAString(){

        String s1 = "Jaimini Mehta is going to switch  job in next 1 month with a package that he desired";

        Map<Character,Long> freqMap = s1
                .chars()
                .mapToObj(c -> (char)c)
                .collect(Collectors
                        .groupingBy(Function.identity(),
                                Collectors.counting()));


        freqMap.entrySet().forEach( k -> System.out.println(k.getKey() + " :: " + k.getValue()));
    }

    /**
     * Q3> longest string in an array of Strings
     */

    public static void longestStringInArrayOfStrings(){
        String[] names = {"sumit", "karan", "GainJavaKnowledge", "Vivek", "MontyNewMemeberOnThisGroup"};

        String longest  = Arrays.stream(names).max(Comparator.comparingInt(String :: length)).orElseGet(null);

        System.out.println(longest);
    }

    /**
     * Q4>Counting words in a sentence
     */

    public static void countingWordsInASentence(){
        String input  = " THis is MY life and I am persueing my goals and I love my LIFE";
        String[] inputs = input.split(" ");

        Map<String, Long> mapWords = Arrays.stream(inputs).map(String::toLowerCase)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        mapWords.forEach((k,v) -> System.out.println(k + " : " + v));
    }

    /**x
     * Q5>Frequency of each element in an array or a list
     * @param args
     */
    public static void findFrequencyOfEachElementInAnArray(){
        List<String> stationeryList = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Stapler", "Note Book", "Pencil");

        Map<String,Long> mapFreq = stationeryList
                .stream()
                .collect(Collectors.groupingBy(Function.identity(),
                        Collectors.counting()));
    }

    /**
     * Q6>Sort the given list of decimals in reverse orders
     * @param args
     */
    public static void sortDecimalsInDescending(){

        List<Double> decimalList = Arrays.asList(12.45, 23.58, 17.13, 42.89, 33.78, 71.85, 56.98, 21.12);
        List<Double>decimalList2 = decimalList
                .stream()
                .sorted(Comparator.reverseOrder())
                .toList();

        decimalList2.forEach(System.out::println);
    }


    /**
     * Q6>join the strings with'[' as prefix , ']] as suffix , and ',' as delimeter
     * @param args
     */
    public static void joinAsDeleimeters(){
        List<String> listOfStrings  = Arrays.asList("Facebook","Google","Twitter","YouTube");

        String joinedString = listOfStrings
                .stream()
                .collect(Collectors.joining(",","[","]"));

        System.out.println(joinedString);

    }

    /**
     * Q7>print given list of integers which are multiple of 5
     * @param args
     */
    public static void printMultipleOf5(){
        List<Integer>listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);

        listOfIntegers.stream()
                .filter(p -> p%5 == 0).forEach(System.out::println);
    }

    /**
     * Q8>find min and max of these numbers
     *
     * @param args
     */
    public static void finsMinAndMaxOfNumbers() {
        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
        int min = listOfIntegers
                .stream()
                .max(Comparator.naturalOrder()).orElseGet(null);

        System.out.println(min);

    }

    /**
     * Q9>Merge two unsorted array into single sorted array
     */
    public static void mergeTwoUnSortedArray() {
        int[] a = new int[]{4, 2, 7, 1};

        int[] b = new int[]{8, 3, 9, 5};

        List<Integer> sortedList = IntStream
                .concat(Arrays.stream(a), Arrays.stream(b))
                .sorted()
                .mapToObj(i -> (Integer) i)
                .toList();

        sortedList.forEach(System.out::print);

    }

    /**
     * Q10> Merge two unsorted arrays into sroted array without duplicates
     */
    public static void mergeTwoUnsortedArrayWithoutDuplicates() {
        int[] a = new int[]{4, 2, 5, 1};

        int[] b = new int[]{8, 1, 9, 5};

        int c[] = IntStream
                .concat(Arrays.stream(a),Arrays.stream(b))
                .sorted()
                .distinct()
                .toArray();

        Arrays.stream(c).forEach(System.out::println);

    }

    /**
     * Q11>Find three max and three min numbers from List
     */
    public static void findThreeMaxAndMinNumbersFromList(){
        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);

        List<Integer> minList = listOfIntegers.
                stream()
                .sorted()
                .limit(3)
                .toList();

        List<Integer> maxList = listOfIntegers
                .stream()
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .toList();

        for (Integer i : minList) {
            System.out.println(i);
        }

        maxList.forEach(System.out::print);
    }

    /**
     * Q12> CHeck if two anagrams are equal or not
     * @param k
     */
    public static void checkIfTwoAnagramsAreEqualOrNot(){
        String s1 = "RaceCar";
        String s2 = "CarRace";

       String c1  = Stream.of(s1.split("")).map(String::toUpperCase).sorted()
               .collect(Collectors.joining());
        String c2  = Stream.of(s2.split("")).map(String::toUpperCase)
                .sorted().collect(Collectors.joining());

       boolean isAnagram = c1.equals(c2);
       if (isAnagram){
           System.out.println("Yes it is Anagaram");
       }else{
           System.out.println("It is not an Anagram");
       }
    }

    public static void displayLines(int k ){
        for (int i = 0; i < k ; i++) {
            System.out.println("-----------------------------------------");
        }
    }

    /**
     * Q13>Find sum of all digits of a number in java 8
     * @param args
     */
    public static void sumOfAllDigitsofANumber(){
        int num = 123456;

        Integer sumOfDigits =
                    Stream.of(String.valueOf(num)
                            .split(""))
                            .collect(Collectors.summingInt(Integer::parseInt));

        System.out.println(sumOfDigits);

    }

    /**
     * Q14>Second largest number in an Integer array
     * @param args
     */
    public static void findSecondLargestNumberInAnArray(){
        int a[] = new int[]{45, 12, 56, 15, 24, 75, 31, 89};

        List<Integer> arr = Arrays.stream(a).boxed().
        collect(Collectors.toList());

        Integer secondLargestInteger = arr.stream()
                .sorted(Comparator.reverseOrder()).skip(1).findFirst().get();

    }

    /**
     * Q15> Given a list of strings, sort them according to increasing order of their length?
     * @param args
     */
    public static void sortAscendingBasedOnLength(){
        List<String> listOfStrings = Arrays.asList("Java", "Python", "C#", "HTML", "Kotlin", "C++", "COBOL", "C");

        List<String> ans = listOfStrings
                .stream()
                .sorted(Comparator
                        .comparing(String::length))
                .collect(Collectors.toList());

        for (String an : ans) {
            System.out.println(an);
        }

    }

    /**
     * Q16>Given an integer array, find sum and average of all elements
     * @param args
     */
    public static void findSUmAndAverageOfAllElements(){
        int[] a = {45, 12, 56, 15, 24, 75, 31, 89};

        IntSummaryStatistics summary = Arrays.stream(a).summaryStatistics();

        long sum = summary.getSum();

        long max = summary.getMax();


        double avg = summary.getAverage();

        System.out.println(avg +" , " + max + " , " + sum);

    }

    /**
     *  Q17> How do you find common elements between two arrays?
     * @param args
     */
    public static void findCommonElementsBetweenTwoArrays(){
        List<Integer> list1 = Arrays.asList(71, 21, 34, 89, 56, 28);

        List<Integer> list2 = Arrays.asList(12, 56, 17, 21, 94, 34);

        list1.stream()
                .filter(list2::contains)
                .forEach(System.out::println);
    }

    /**
     * Q18> Reverse each word of a string using Java 8 streams?
     * @param args
     */
    public static void reverseEachWord(){
        String str = "Java Concept Of The Day";

        String reversedStr = Stream.of(str).sorted(Comparator.reverseOrder())
                .toString();

        System.out.println("Reveresed String is " + reversedStr);
    }

    /**
     * Q19>Find sum of first 10 natural numbers
     * @param args
     */
    public static void findSum(){
        long sum = IntStream.range(1,11).sum();
        System.out.println("ans  = " +sum);
    }

    /**
     * Q20> Reverse an Integer array
     * @param args
     */
    public static void reverseAnIntegerArray(){
        int[] array = new int[] {5, 1, 7, 3, 9, 6};
        int [] reverseArray = IntStream.rangeClosed(1,array.length)
                .map(i -> array.length-i).toArray();

        System.out.println("Reversed array   "  );
        for (int i : reverseArray) {
            System.out.print(  i + ", " );
        }
    }

    /**
     * Q21>First 10 even numbers
     * @param args
     */
    public static void findFirstTenEvenNumbers(){
        IntStream.rangeClosed(1,10)
                .map(i -> i*2)
                .forEach(System.out::println);
    }

    /**
     * Q22>Find most repeated element in the array
     * @param args
     */
    public static void mostRepeatedElementInAnArray(){
        List<String> listOfStrings = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Pen", "Note Book", "Pencil");

        Map<String,Long> elementCountMap =
                listOfStrings.stream()
                        .collect(Collectors.groupingBy(Function.identity(),
                                Collectors.counting()));

        Map.Entry<String,Long> mostFrequentElement =
                elementCountMap.entrySet().stream().max(Map.Entry.comparingByValue()).get();

        System.out.println("Most frequent element " + mostFrequentElement.getKey());

        System.out.println("Most frequent Count " + mostFrequentElement.getValue());
    }

    /**
     * 23) Palindrome program using Java 8 streams
     * @param args
     */
    public static void isPalindrome(){
        String str = "ROTATOR";

        boolean isPalindrome =
               IntStream.range(0,str.length()/2).noneMatch( i -> str.charAt(i)!= str.charAt(str.length() -i - 1));

        if (isPalindrome){
            System.out.println("Itis a plaindrome");
        }else{
            System.out.println("Not a palindrome");
        }
    }

    /**
     * Q24>24) Given a list of strings, find out those strings which start with a number?
     * @param args
     */
    public static void findGivenStringWithNumber(){
        List<String> listOfStrings = Arrays.asList("One", "2wo", "3hree", "Four", "5ive", "Six");

        listOfStrings
                .stream()
                .filter(i -> Character.isDigit(i.charAt(0)))
                .forEach(System.out::println);
    }


    /**
     * Q25>Extract duplicate elements from a String
     * @param args
     */
    public static void duplicateElementsFromAString(){
        List<Integer> listOfIntegers = Arrays.asList(111, 222, 333, 111, 555, 333, 777, 222);

        Set<Integer> uniqueElements = new HashSet<>();

        Set<Integer> duplicateEleemnts =
                listOfIntegers
                        .stream()
                        .filter(i -> ! uniqueElements.add(i))
                        .collect(Collectors.toSet());
    }

    /**
     * @26>Print duplicate Characters in a String
     * @param args
     */
    public static void printDuplicateCharacters(){
        String inputString = "Java Concept Of The Day".replaceAll("\\s+", "").toLowerCase();

        Set<String> uniqueChar = new HashSet<>();

        Set<String> duplicateChars = Stream.of(inputString.split(""))
                .toList()
                .stream()
                .filter(i -> !uniqueChar.add(i))
                .collect(Collectors.toSet());

        //another way
        Set<String>duplicateChars2 = Arrays.stream(inputString.split(""))
                .filter(i -> ! uniqueChar.add(i))
                .collect(Collectors.toSet());
    }

    /**
     * Q27> Find First Repeated character in a String
     * @param args
     */
    public static void findFirstRepeatedCharInAString(){
        String inputString = "Java Concept Of The Day".replaceAll("\\s+", "").toLowerCase();

    Map<String,Long> charCountMap =
            Arrays.stream(inputString.split(""))
                    .collect(Collectors.groupingBy(Function.identity(),
                            LinkedHashMap::new,
                            Collectors.counting()));

    String firstRepeatedChar = charCountMap
            .entrySet()
            .stream()
            .filter(en -> en.getValue() > 1)
            .map(en -> en.getKey())
            .findFirst()
            .get();

        System.out.println(firstRepeatedChar);
    }

    /**
     * Q29>Find first repeating non character in the String
     * @param args
     */
    public static void firstRepeatedNonCharacter(){
        String inputString = "Java Concept Of The Day".replaceAll("\\s+", "").toLowerCase();

        Map<String,Long> charCountMap =
                Arrays.stream(inputString.split(""))
                        .collect(Collectors.groupingBy(Function.identity(),
                                LinkedHashMap::new,
                                Collectors.counting()));

        String firstNonRepeatedChar =
                charCountMap
                        .entrySet()
                        .stream()
                        .filter(en -> en.getValue() == 1)
                        .map(en -> en.getKey())
                        .findFirst()
                        .get();

    }

    /**
     * Q29>Find Fibonnaci series
     *
     * @param args
     */
    public static void fibonacciSeries(){
        Stream.iterate(new int[]{0,1} ,f-> new int[]{f[1],f[0] + f[1]})
                .limit(10)
                .map(f -> f[0])
                .forEach(i -> System.out.println(i + " "));

    }


    /**
     * Q30>First 10 odd numbers
     * @param args
     */
    public static void firstTenOddNumbers(){
        Stream.iterate(new int[] {1,3}, f -> new int[] {f[1],f[1]+2})
                .limit(10)
                .map(f -> f[0])
                .forEach(i -> System.out.println(i + " "));
    }

    /**
     * Q31>Get last element of an Array
     * @param args
     */
    public static void getLatElementOfAnArray(){
        List<String> listOfStrings = Arrays.asList("One", "Two", "Three", "Four", "Five", "Six");

        String lastElement =
                listOfStrings
                        .stream()
                        .skip(listOfStrings.size()-1)
                        .findFirst()
                        .get();
    }

    /**
     * Q32>Age of person in years
     * @param args
     */
    public static void findAgeOfPersonInYears(){
        LocalDate birthDay = LocalDate.of(1985,12,21);
        LocalDate today = LocalDate.now();
        System.out.println(ChronoUnit.YEARS.between(birthDay,today));

    }

    /**
     * Q33> Get name of an Employee with second Highest salary
     * @param employeeList
     */
    public static void getNameOfEmployeeWithSecondHighestSalary(List<Employee> employeeList){

        List<Employee> empList = employeeList
                .stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .skip(employeeList.size()-2)
                .limit(1)
                .toList();

        String name = empList.get(0).getName();

        System.out.println("Employee with second highest salary is " + name);

    }

    /**
     * Q34> find ifrst Non repeated character in a String
     * @param args
     */

    public static void findFirstNonRepeatedCharacterInAString(){
        String inputString = "Java Concept Of The Day".replaceAll("\\s+", "").toLowerCase();
        String[] charArr = inputString.split("");
       HashMap<String,Long> linkedHm =  Arrays
                .stream(charArr)
                .collect(Collectors
                        .groupingBy(
                        Function.identity(),
                       LinkedHashMap::new,
                        Collectors.counting()));

       String ch = linkedHm
               .entrySet()
               .stream()
               .filter(i -> i.getValue() == 1)
               .map(en -> en.getKey())
               .findFirst()
               .get();

        System.out.println("Unique character is " + ch);

    }
    public static void main(String[] args) {

        separateOddAndEvenNumbers();

        System.out.println("------------------------------------");
        frequencyOfEachCharacterInAString();

        System.out.println("------------------------------------------");
        longestStringInArrayOfStrings();

        System.out.println("-----------------------------------------");
        countingWordsInASentence();

        displayLines(3);
        finsMinAndMaxOfNumbers();

        displayLines(2);
        findThreeMaxAndMinNumbersFromList();

        List<Employee> empList = new ArrayList<>();
        empList.add(new Employee(1, "Yanksha", 28, 123, "F", "HR", "Blore", 2020));
        empList.add(new Employee(2, "Francesca", 29, 120, "F", "HR", "Hyderabad", 2015));
        empList.add(new Employee(3, "Ramesh", 30, 115, "M", "HR", "Chennai", 2014));
        empList.add(new Employee(4, "Melanie", 32, 125, "F", "HR", "Chennai", 2013));

        empList.add(new Employee(5, "Padma", 22, 150, "F", "IT", "Noida", 2013));
        empList.add(new Employee(6, "Milad", 27, 140, "M", "IT", "Gurugram", 2017));
        empList.add(new Employee(7, "Uzma", 26, 130, "F", "IT", "Pune", 2016));
        empList.add(new Employee(8, "Ali", 23, 145, "M", "IT", "Trivandam", 2015));
        empList.add(new Employee(9, "Ram", 25, 160, "M", "IT", "Blore", 2010));

        displayLines(2);

        getNameOfEmployeeWithSecondHighestSalary(empList);

        displayLines(3);

        findFirstRepeatedCharInAString();

        displayLines(2);

        findFirstNonRepeatedCharacterInAString();

    }
}
