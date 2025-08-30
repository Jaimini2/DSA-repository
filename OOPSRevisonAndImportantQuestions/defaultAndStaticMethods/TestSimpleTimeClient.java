package OOPSRevisonAndImportantQuestions.defaultAndStaticMethods;

public class TestSimpleTimeClient {
    public static void main(String... args) {
        TimeClient myTimeClient = new SimpleTimeClient();
        System.out.println("Current time: " + myTimeClient.toString());
        System.out.println("Time in California: " +
                myTimeClient.getZonedDateTime("Blah blah").toString());
    }
}

/**
 * Extending interfaces that contain default methods
 *
 * When you extend an interface that contains a default method , you can do the following :
 **
 * 1) Not mention the default method at all, which lets your extended interface inherit the default method.
 * 2) Redeclare the default method, which makes it abstract.
 * 3) Redefine the default method, which overrides it.
 */