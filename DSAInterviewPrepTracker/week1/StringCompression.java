package DSAInterviewPrepTracker.week1;

/**
 * Q5) String Compression
 * Given an array of characters chars, compress it using the following algorithm:
 * Begin with an empty string s. For each group of consecutive repeating characters in chars:
 *
 * If the group's length is 1, append the character to s.
 * Otherwise, append the character followed by the group's length.
 * The compressed string s should not be returned separately, but instead, be stored in the input character array chars. Note that group lengths that are 10 or longer will be split into multiple characters in chars.
 *
 * After you are done modifying the input array, return the new length of the array.
 * You must write an algorithm that uses only constant extra space.
 */
public class StringCompression {

    public int compress(char[] chars) {

        int write = 0;
        for (int i =0 ; i < chars.length;){
            int numOfChar = 0;
            char currChar = chars[i];
           while(i < chars.length && chars[i] == currChar){
               i++;
               numOfChar++;
           }

           chars[write++] = currChar;
           //write the count if > 1
            if(numOfChar > 1){
                for (char c : String.valueOf(numOfChar).toCharArray()){
                    chars[write++] = c;
                }
            }
        }
        return write;
    }

  /*  public int compress2(char[] chars) {
        int write = 0;
        int read = 0;

        while (read < chars.length) {
            char currentChar = chars[read];
            int count = 0;

            // Count occurrences of currentChar
            while (read < chars.length && chars[read] == currentChar) {
                read++;
                count++;
            }

            // Write the character
            chars[write++] = currentChar;

            // Write the count if > 1
            if (count > 1) {
                for (char c : String.valueOf(count).toCharArray()) {
                    chars[write++] = c;
                }
            }
        }

        return write;
    }*/

    public static void main(String[] args) {

        char chars[] = {'a','a','b','b','c','c','c'};

        StringCompression sc = new StringCompression();

      int ans =   sc.compress(chars);

        System.out.println(ans);

    }
}
