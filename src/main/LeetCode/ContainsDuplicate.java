package LeetCode;
/*
Contains Duplicate (Leet Code: 217)
Given an integer array nums, return true if any value appears more than once in the array, otherwise return false.
Example 1:
Input: nums = [1, 2, 3, 3]   Output: true
Example 2:
Input: nums = [1, 2, 3, 4]   Output: false
 */

import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ContainsDuplicate {

    public boolean containsDuplicate(int[] nums) {
        Set<Integer> st = new HashSet<>(Arrays.stream(nums).boxed().collect(Collectors.toSet()));
        if (nums.length != st.size()) {
            return true;
        }
        return false;
    }

    // Correct approach

//        Set<Integer> seen=new HashSet<>();
//        for (int num:nums){
//            if (seen.contains(num)){
//                return true;
//            }
//            seen.add(num);
//
//        }
//        return false;
//    }

    public static void main(String[] args) {
        ContainsDuplicate cd=new ContainsDuplicate();
        int[] inp= {1,2,3,4,5};
        System.out.println(cd.containsDuplicate(inp));
        int[] inp1= {1,2,3,4,4};
        System.out.println(cd.containsDuplicate(inp1));
        int[] inp2= {};
        System.out.println(cd.containsDuplicate(inp2));
    }
}
