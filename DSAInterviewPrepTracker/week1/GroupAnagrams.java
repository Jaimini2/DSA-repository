package DSAInterviewPrepTracker.week1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/**
 * Q10 ) Group Anagrams
 * Given an array of strings strs, group the anagrams together. You can return the answer in any order.
 */
public class GroupAnagrams {

    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String,List<String>> stringMap = new HashMap<>();

        for (int i =0 ; i < strs.length;i++){
            char[] chars = strs[i].toCharArray();

            Arrays.sort(chars);
            String key = new String(chars);

            if (stringMap.computeIfAbsent(key,p -> new ArrayList<>()).add(key));

        }

        return  new ArrayList<>(stringMap.values());

    }

    public static void main(String[] args) {

    }
}
