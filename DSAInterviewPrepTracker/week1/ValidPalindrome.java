package DSAInterviewPrepTracker.week1;

import java.util.Locale;

/**
 * Q9)Check for a  Valid palindrome
 */
public class ValidPalindrome {

    public boolean isPalindrome(String s) {

        if (s == null || s.length() <= 1) return true;

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            while ((left < right) && !Character.isLetterOrDigit(s.charAt(left))) left++;
            while ((left < right) && !Character.isLetterOrDigit(s.charAt(right))) right--;

            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }

        }
        return true;
    }

    public boolean isPalindrome2(String s) {

        char[] temp = new char[s.length()];
        int len = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                temp[len++] = (char) (c + 32);
            } else if (c >= 'a' && c <= 'z') {
                temp[len++] = c;
            } else if (c >= '0' && c <= '9') {
                temp[len++] = c;
            }
        }
        for (int i = 0; i < len / 2; i++) {
            if (temp[i] != temp[len - i - 1]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        ValidPalindrome vp = new ValidPalindrome();

        boolean val = vp.isPalindrome("0P");
        System.out.println(val);
    }
}
