package main.Stream;


import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class demo {
    public static void main(String[] args) {
        List<Integer> nums= Arrays.asList(3,2,4,6,8,5);

//        Stream<Integer> s1=nums.stream();
//        System.out.println(s1.filter(n-> n%2==0).map(n-> n*2).reduce(0,(c,e)-> c+e));
        int result= nums.stream().filter(n -> n%2==0).map(n-> n*2).reduce(0,(c,e)->(c+e));
        System.out.println(result);

    }
}
