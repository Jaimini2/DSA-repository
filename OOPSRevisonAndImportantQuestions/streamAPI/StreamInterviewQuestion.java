package OOPSRevisonAndImportantQuestions.streamAPI;

import java.util.Arrays;
import java.util.List;

/**
 * convert array of strings into a list by appending / after every index making it look like a directory structure
 * for eg: a[] = {"home","hackerearth","contests"} will become /home/hackerearth/contests
 *
 */
public class StreamInterviewQuestion {

    public String solve(List<String> arr){
        String result = "";

        result = arr.stream().reduce("", (a,b) -> a + "/" + b).toString();

        return result;
    }

    public static void main(String[] args) {

        String a[] = {"home","hackerearth","contest"};

        StreamInterviewQuestion stiq = new StreamInterviewQuestion();

        System.out.print(stiq.solve(Arrays.stream(a).toList()));


    }
}
