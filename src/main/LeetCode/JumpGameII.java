package LeetCode;

/*   Leet Code  # 45
You are given a 0-indexed array of integers nums of length n. You are initially positioned at index 0.
Each element nums[i] represents the maximum length of a forward jump from index i. In other words, if you are at index i, you can jump to any index (i + j) where:
0 <= j <= nums[i] and
i + j < n
Return the minimum number of jumps to reach index n - 1. The test cases are generated such that you can reach index n - 1.
Example 1:
Input: nums = [2,3,1,1,4]
Output: 2
Explanation: The minimum number of jumps to reach the last index is 2. Jump 1 step from index 0 to 1, then 3 steps to the last index.
Example 2:
Input: nums = [2,3,0,1,4]
Output: 2
It's guaranteed that you can reach nums[n - 1].
 */

public class JumpGameII {
    /* Greedy approach
    Find the farthest Index of the given coverage. currEndIndx is the end index of a coverage.
    calculate the farthestIndex on the go and increment the jump while i = currEndIndex.
    [2, 3,1 ,1,4]
     */
    public int jump(int[] nums) {
        int currEndIndx = 0;   // End Index of the given coverage
        int farthestIndx = 0;  // Keep Calculate the farthest Index for next coverage
        int numJumps = 0;

        for (int i = 0; i <nums.length-1; i++){
            farthestIndx = Math.max(farthestIndx, i+nums[i]);
            if (i==currEndIndx){
                currEndIndx = farthestIndx;
                numJumps++;
            }

        }
        return numJumps;
    }

    public static void main(String[] args) {
        JumpGameII jII = new JumpGameII();
        int[] nums={2,3,1,1,4};
        System.out.println(jII.jump(nums));  // O/p 3

        int[] nums1={2,3,0,1,4};
        System.out.println(jII.jump(nums1));
    }
}
