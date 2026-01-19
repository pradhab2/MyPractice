package LeetCode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Test {


    public static void main(String[] args) {
//        Map<Integer , String> map = new HashMap<>(2);
//        map.put(1,"One");
//        map.put(2,"Two");
//        map.put(3,"Three");
//        map.put(4,"Four");
//        map.put(5,"Five");
//        map.put(6,"Six");
//        for (Map.Entry<Integer, String> entry: map.entrySet()){
//            System.out.println("Key: " + entry.getKey() + " Value: " + entry.getValue());
//        }
//        System.out.println("Size of the map is: " + map.size());

//        int[] sl= new int[26];
//        sl[5]=20;
//        System.out.println(Arrays.toString(sl));
//        String s= "Balaram";
//        System.out.println(Arrays.asList(s.split("")));
//        System.out.println('a'-'A');
        String str = "hello";
        int[] ca = new int[26];
        for (char ch : str.toCharArray()) {
            ca[ch - 'a']++;
        }
        System.out.println(Arrays.toString(ca));


    }
}
