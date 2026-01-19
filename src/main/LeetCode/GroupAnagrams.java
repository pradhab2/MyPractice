package LeetCode;
/*
Given an array of strings strs, group the anagrams together. You can return the answer in any order.
Example 1:
Input: strs = ["eat","tea","tan","ate","nat","bat"]
Output: [["bat"],["nat","tan"],["ate","eat","tea"]]

Explanation:
There is no string in strs that can be rearranged to form "bat".
The strings "nat" and "tan" are anagrams as they can be rearranged to form each other.
The strings "ate", "eat", and "tea" are anagrams as they can be rearranged to form each other.
 */

/*
Thought: We will sort each word and store in Hash Map with the sorted word as key and values as Array of Anagrams.
Later make list of the Grouped anagrams from the values of the hash map
 */

import java.util.*;

public class GroupAnagrams {

    // Approach 1: Simple understanding
//    public String sortedStr(String inpStr) {
//        char[] arry = inpStr.toCharArray();
//        Arrays.sort(arry);
//        return new String(arry);
//
//    }
//
//    public List<List<String>> mapToList(Map<String, List<String>> map) {
//        List<List<String>> res = new ArrayList<>();
//        res.addAll(map.values());
//        return res;
//
//    }
//
//    public List<List<String>> groupAnagrams(String[] strs) {
//        Map<String, List<String>> map = new HashMap<>();
//        for (String str : strs) {
//            String sortedStr = sortedStr(str);
//            map.putIfAbsent(sortedStr, new ArrayList<>());
//            map.get(sortedStr).add(str);
//        }
//        return mapToList(map);
//    }

    // **** Approach 2: Compact code

    public List<List<String>> groupAnagrams(String[] strs){
        if (strs == null || strs.length==0 ) return new ArrayList<>();
        Map<String,List<String>> hm=new HashMap<>();
        for (String str : strs){
            char[] ca=new char[26];
            for (char c:str.toCharArray()) ca[c -'a']++;
            String keyStr=String.valueOf(ca);
            if (!hm.containsKey(keyStr)) hm.put(keyStr,new ArrayList<>());
            hm.get(keyStr).add(str);
        }
        return new ArrayList<>(hm.values());
    }

    public static void main(String[] args) {
        GroupAnagrams ga=new GroupAnagrams();
        String[] inp={"eat","tea","tan","ate","nat","bat"};
//        String[] inp={"kji"};
        System.out.println(ga.groupAnagrams(inp));
    }

}



/*
Time Complexity: O(N * K)
N: The number of strings in the input array strs.
K: The maximum length of a string in strs.
Explanation:
The outer loop iterates through each of the N strings in the strs array.
Inside the loop, there is an inner process to create a frequency count array (of fixed size 26) and convert it to a string key:
Iterating over the characters of a string takes O(K) time.
Converting the fixed-size character array ca to a string keyStr takes O(26) time, which is constant time, O(1).
Map operations (containsKey, put, get) are on average constant time, O(1).
Since the O(K) operation is performed for each of the N strings, the total time complexity is O(N * K).
Space Complexity: O(N * K)
N: The number of strings in the input array strs.
K: The maximum length of a string in strs.
Explanation:
The primary space usage comes from the HashMap hm.
In the worst-case scenario, all strings could be distinct anagram groups (e.g., if all input strings are unique and have no anagrams of each other). In this case, the HashMap would store all N strings.
The total length of all strings stored across all values in the map is proportional to the total number of characters in the input, which is N * K (if we consider K as the average or maximum length).
The char array ca uses a fixed size of 26, which is constant space and does not affect the overall complexity.
The returned ArrayList also holds references to all N strings.
Therefore, the space complexity is dominated by the storage required for the output list and the hash map, leading to O(N * K)
 */

