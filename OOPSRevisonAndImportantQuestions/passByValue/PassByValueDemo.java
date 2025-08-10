package OOPSRevisonAndImportantQuestions.passByValue;

public class PassByValueDemo {

    // change parameter in passMethod()
    public static void passMethod(int p) {
        p = 10;
    }

    public static void main(String[] args) {

        int x = 3;

        // invoke passMethod() with
        // x as argument
        passMethod(x);

        // print x to see if its
        // value has changed
        System.out.println("After invoking passMethod, x = " + x);

    }


}
