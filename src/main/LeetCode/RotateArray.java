package LeetCode;

/* LeetCode 189
Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.
Example 1:
Input: nums = [1,2,3,4,5,6,7], k = 3
Output: [5,6,7,1,2,3,4]
Explanation:
rotate 1 steps to the right: [7,1,2,3,4,5,6]
rotate 2 steps to the right: [6,7,1,2,3,4,5]
rotate 3 steps to the right: [5,6,7,1,2,3,4]
Example 2:
Input: nums = [-1,-100,3,99], k = 2
Output: [3,99,-1,-100]
Explanation:
rotate 1 steps to the right: [99,-1,-100,3]
rotate 2 steps to the right: [3,99,-1,-100]
 */

import java.util.Arrays;

public class RotateArray {
    public int[] revArray(int[] inp, int l, int r){
        while (l<r){
            int temp=inp[l];
            inp[l]=inp[r];
            inp[r] = temp;
            l++;
            r--;
        }
return inp;


    }
    public void rotate(int[] nums, int k) {
        int len=nums.length;
        revArray(nums,0,len-1);
        revArray(nums,0,k-1);
        revArray(nums,k,len-1);

    }

    public static void main(String[] args) {
        RotateArray ra=new RotateArray();
        int[] nums={1,2,3,4,5,6,7};
        ra.rotate(nums,3);
        System.out.println(Arrays.toString(nums));
        int[] nums1={-1,-100,3,99};
        ra.rotate(nums1,2);
        System.out.println(Arrays.toString(nums1));
    }
}
