package main.Stream;

/* Requirement : multiply each number by 2 and take the sum */

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ParallelStream {


    public static void main(String[] args) {
        Random ran=new Random();
        int size = 10000;
        List<Integer> nums= new ArrayList<>(size);

        for (int i = 1; i<=size; i++){
            nums.add(ran.nextInt(1000));
        }
       // Option 1: regular way
        long start1= System.currentTimeMillis();
        long res1=nums
                .stream()
                .map(n-> n*2 )
                .reduce(0,(c,e)-> c+e);
        long end1=System.currentTimeMillis();
        System.out.println("Time taken for Option1: "+(end1-start1));

        // Option 2: using mapToInt
        long start2= System.currentTimeMillis();
        long res2=nums
                .stream()
                .mapToInt(n-> {
                    try {
                        Thread.sleep(1);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    return n * 2;
                })
                .sum();
        long end2=System.currentTimeMillis();
        System.out.println("Time taken for Option2: "+(end2-start2));

        //Option3 : Using Parallel Stream
        long start3= System.currentTimeMillis();
        long res3=nums
                .parallelStream()
                .mapToInt(i-> {
                    try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return i * 2;
        }).sum();
        long end3=System.currentTimeMillis();
        System.out.println("Time taken for Option3: "+(end3-start3));

        System.out.println("Result1="+res1+", Result2="+res2+", Result3="+res3);
    }

}
