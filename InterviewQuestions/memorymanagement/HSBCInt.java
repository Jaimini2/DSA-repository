package InterviewQuestions.memorymanagement;

public class HSBCInt {

    public int processMessage(String s){


       String[] st =  s.split(" ");
        StringBuilder numVal = new StringBuilder();
        for (int i =0 ; i < s.length();i++){

            if (s.charAt(i)>= 0 && s.charAt(i)<= 9){
                numVal.append(s.charAt(i));
            }
        }




        int transactionNum = Integer.parseInt(numVal.toString());

        return transactionNum;
    }

    public static void main(String[] args) {

    }
}
