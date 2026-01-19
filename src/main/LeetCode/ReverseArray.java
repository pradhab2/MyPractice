package LeetCode;

import java.util.Arrays;

public class ReverseArray {
    public int[] revArray(int[] str){
        int l=0;
        int r=str.length-1;
        while (l<r){
            int temp=str[l];
            str[l]=str[r];
            str[r] = temp;
            l++;
            r--;
        }
return str;

    }

    public static void main(String[] args) {
        ReverseArray ra=new ReverseArray();
        System.out.println(Arrays.toString(ra.revArray(new int[]{1,2,3,4,5,6,7})));
    }
}
