package OOPSRevisonAndImportantQuestions.optional;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;

/**
 * https://www.baeldung.com/java-optional#bd-or-else-throw
 */
public class OptionalExample {

   String abc;
   Optional<String> opt = Optional.of("default");


   String getMyDefault(){
       System.out.println("Calling default method ...");
       return "default";
   }

    @Test
    public void whenCreatesEmptyOptional_thenCorrect(){
        Optional<String> empty = Optional.empty();
        assertFalse(empty.isPresent());
    }


    @Test(expected = NullPointerException.class)
    public void givenNull_whenThrowsErrorOnCreate_thenCorrect() {
        String name = null;
        Optional.of(name);
    }

    /**
     * In case we  expect some null values ,we can use the ofNullable() method
     *By doing this , if we pass in a null reference , it doesn't throw an exception but rather returns an empty Optional Object
     */
    @Test
    public void givenNonNull_WhenCreatesNullable_thenCorrect(){
        String name = "baeldung";
        Optional<String> opt = Optional.ofNullable(name);
        assertTrue(opt.isPresent());
    }

    @Test
    public void givenNull_whenCreatesNullable_thenCorrect() {
        String name = null;
        Optional<String> opt = Optional.ofNullable(name);
        assertFalse(opt.isPresent());
    }


    /**
     * isPresent and isEmpty()
     */
    @Test
    public void testIsPresentAndIsEmpty(){
        Optional<String> opt = Optional.of("Baeldung");

        Optional<String> opt2 = Optional.empty();

        assertTrue(opt.isPresent());
        assertTrue(opt2.isEmpty());
    }

    @Test
    public void testIfPresentWorks(){
        Optional<String> opt = Optional.of("properValue");
        opt.ifPresent(p -> System.out.println(p.length()));
    }

    @Test
    public void whenOrElseWorksThenCorrect(){
        String nullName = null;
        String a1 = Optional.ofNullable(nullName).orElse("John");
        assertEquals("John",a1);
    }

    @Test
    public void whenOrElseGetAndOrElseOverlap_thenCorrect() {
        String text = null;

        String defaultText = Optional.ofNullable(text).orElseGet(this::getMyDefault);
        assertEquals("Default Value", defaultText);

        defaultText = Optional.ofNullable(text).orElse(getMyDefault());
        assertEquals("Default Value", defaultText);
    }

    @Test
    public void whenOrElseGetAndOrElseDiffer_thenCorrect() {
        String text = "Text present";

        System.out.println("Using orElseGet:");
        String defaultText
                = Optional.ofNullable(text).orElseGet(this::getMyDefault);
        assertEquals("Text present", defaultText);

        System.out.println("Using orElse:");
        defaultText = Optional.ofNullable(text).orElse(getMyDefault());
        assertEquals("Text present", defaultText);
    }

    @Test
    public void whenOptionalFilterWorksThenCorrect(){
        Integer year = 2025;
        boolean  currYear = Optional.of(year).filter( y -> y == 2025).isPresent();
        System.out.println(currYear);
    }

    @Test
    public void givenOptional_WhenMapWorks_ThenCorrect(){
        List<String> companyNames = Arrays.asList("Oracle","Persistant","HSBC","PayPal","MasterCard","Nice");
        Optional<List<String>> listOptional = Optional.of(companyNames);

        int size = listOptional.map(List::size).orElse(0);
        assertEquals(6,size);
    }

    /**
     * Just like the map() method, we also have the flatMap() method as an alternative for transforming values.
     * The difference is that map transforms values only when they are unwrapped whereas flatMap takes a wrapped value
     * and unwraps it before transforming it.
     */
    @Test
    public void givenOptional_WhenFlatMapWorks_ThenCorrect(){
        Person person = new Person("Jai",32,"def");
        Optional<Person> personOpt = Optional.of(person);

        Optional<Optional<String>> nameOfperson = personOpt.map(Person::getName);
        Optional<String> nameOptional = nameOfperson.orElseThrow(IllegalAccessError::new);
        String name1 = nameOptional.orElse(" ");

        assertEquals("Jai",name1);


        //Approach 2 using flatMap

       String nameOfPerson2 = personOpt.flatMap(Person::getName).orElse(" ");
        assertEquals("Jai",nameOfPerson2);
    }

    public static void main(String[] args) {
        OptionalExample oe = new OptionalExample();

        oe.whenCreatesEmptyOptional_thenCorrect();

        //oe.givenNull_whenThrowsErrorOnCreate_thenCorrect();

        oe.givenNonNull_WhenCreatesNullable_thenCorrect();

        oe.testIsPresentAndIsEmpty();

        oe.whenOrElseGetAndOrElseDiffer_thenCorrect();

        oe.whenOptionalFilterWorksThenCorrect();

        oe.givenOptional_WhenMapWorks_ThenCorrect();

        Person person = new Person("Jaimini",32,"ABC");
        Optional<Person> personOpt = Optional.ofNullable(person);


    }
}
