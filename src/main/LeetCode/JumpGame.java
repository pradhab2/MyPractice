package LeetCode;

// Leet Code 55

/*
You are given an integer array nums. You are initially positioned at the array's first index, and each element in the array represents your maximum jump length at that position.

Return true if you can reach the last index, or false otherwise.

Example 1:

Input: nums = [2,3,1,1,4]
Output: true
Explanation: Jump 1 step from index 0 to 1, then 3 steps to the last index.
Example 2:

Input: nums = [3,2,1,0,4]
Output: false
Explanation: You will always arrive at index 3 no matter what. Its maximum jump length is 0, which makes it impossible to reach the last index.

 [2, 3, 1, 1, 4]      True
  0  1  2  3  4   i
  2  4  3  4      maxXndex = max(maxIndex, i+array[i]

 [3, 2, 1, 0, 4]      False
  0  1  2  3  4   i
  3  3  3  3      maxXndex = max(maxIndex, i+array[i]

 */

/* Sudo Code

boolean jumpGame(array){
for ( i=0, i < len(array))
    maxIndex=0;
    if (i > maxIndex) return False;
    maxIndex= max(maxIndex, i+array[i]);
    if (maxIndex=size(array)-1 return True;

return True;

 */

import static java.lang.Math.max;

public class JumpGame {

    public boolean canJump(int[] nums) {
        int maxIndex=0;
        for (int i =0; i < nums.length; i++){
            if ( i > maxIndex) return false;
            maxIndex = max(maxIndex, i+nums[i]);
            if (maxIndex == nums.length-1) return true;
        }
        return  true;
    }




    public static void main(String[] args) {
        JumpGame jg= new JumpGame();
        int[] nums={2, 3, 1, 1, 4};
        System.out.println(jg.canJump(nums));
        int[] nums2={3, 2, 1, 0, 4};
        System.out.println(jg.canJump(nums2));
        int[] nums3={1};
        System.out.println(jg.canJump(nums3));


    }
}

/* Time complexity O(n) and Space Complexity O(1) */
