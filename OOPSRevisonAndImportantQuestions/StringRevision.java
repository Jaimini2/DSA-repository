package OOPSRevisonAndImportantQuestions;

public class StringRevision {

    public static void main(String[] args) {

        String s = "str1";

        String s2 = "str2";

        String s3 = new String("ABC");
        String s4 = s3.concat("DEF");

        s.concat(s2);
        System.out.println(s);
        System.out.println("Final String " + s2);

        s3.concat("DEF");
        System.out.println(s3);

    }
}
