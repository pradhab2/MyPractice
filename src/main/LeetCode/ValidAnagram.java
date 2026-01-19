package LeetCode;

/*
Given two strings s and t, return true if t is an anagram of s, and false otherwise.
Anagram means the frequency of characters in a string is same as in the other string.
Example 1:
Input: s = "anagram", t = "nagaram"
Output: true
Example 2:
Input: s = "rat", t = "car"
Output: false

Intuition: 1. If the size mismatches return False

 */

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ValidAnagram {
// Approach 1 , using Hash Map to count the character frequency and decrement while traversing the second string
//    public  boolean validAnagram(String s, String t){
//        if (s.length() != t.length()){
//            return false;
//        }
//
//        Map<Character, Integer> counter=new HashMap<>();
//
//        for (int i=0; i<s.length(); i++){
//            char chr=s.charAt(i);
//            counter.put(chr,counter.getOrDefault(chr,0)+1);
//        }
////        System.out.println(counter);
//        for (int i=0; i<t.length(); i++) {
//            char chr = t.charAt(i);
//
//            if (!counter.containsKey(chr) || counter.get(chr) == 0) {
//                return false;
//            }
//            counter.put(chr, counter.get(chr) - 1);
//
//        }
//
//        return true;
//    }
//    Time complexity: O(n)
//     Space complexity:O(26) → O(1)

    // Approach 2: Using fixed length memory and ascii value

    public boolean validAnagram(String s, String t){
        if (s.length() != t.length()){
            return false;
        }

        int[] sl= new int[58];  // to handle capital letter 'A'=65 and 'z'=122, we need 58 if it is all small letter we can have the length of 26


        for (int i=0; i < s.length(); i++){
            sl[s.charAt(i)-'A'] = sl[s.charAt(i)-'A']+1;
        }

        System.out.println(Arrays.toString(sl));

        for (int i=0; i < t.length(); i++){
            if (sl[t.charAt(i)-'A'] == 0){
                return false;
            }
            sl[t.charAt(i)-'A'] = sl[t.charAt(i)-'A']-1;
        }

        return true;
    }



    public static void main(String[] args) {
        ValidAnagram obj=new ValidAnagram();
        System.out.println(obj.validAnagram("anagram",  "nagaram"));
        System.out.println(obj.validAnagram("Anagraz",  "nagAraz"));
        System.out.println(obj.validAnagram("tar",  "rat"));
        System.out.println(obj.validAnagram("maya",  "may"));


    }
}
