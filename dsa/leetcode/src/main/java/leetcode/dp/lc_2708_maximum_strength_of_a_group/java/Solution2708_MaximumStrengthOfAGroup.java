package leetcode.dp.lc_2708_maximum_strength_of_a_group.java;

// Problem: Maximum Strength of a Group
// Approach 1/1: Lookkkk At My Solution
// Source: https://leetcode.com/problems/maximum-strength-of-a-group/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2708 - Maximum Strength of a Group (Medium)
 *
 * You are given a 0-indexed integer array nums representing the score of students in an exam. The teacher
 * would like to form one non-empty group of students with maximal strength, where the strength of a group
 * of students of indices i_0, i_1, i_2, ... , i_k is defined as nums[i_0] * nums[i_1] * nums[i_2] * ... *
 * nums[i_k].
 *
 * Return the maximum strength of a group the teacher can create.
 *
 * Example 1:
 *
 * Input: nums = [3,-1,-5,2,5,-9]
 * Output: 1350
 * Explanation: One way to form a group of maximal strength is to group the students at indices [0,2,3,4,5].
 * Their strength is 3 * (-5) * 2 * 5 * (-9) = 1350, which we can show is optimal.
 *
 * Example 2:
 *
 * Input: nums = [-4,-5,-4]
 * Output: 20
 * Explanation: Group the students at indices [0, 1] . Then, we'll have a resulting strength of 20. We
 * cannot achieve greater strength.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 13
 *
 * - -9 <= nums[i] <= 9
 */
public class Solution2708_MaximumStrengthOfAGroup {
    public long maxStrength(int[] nums) {
        ArrayList<Integer> pos=new ArrayList<>();
        ArrayList<Integer> neg=new ArrayList<>();
        for(int i:nums){
            if(i<0){
                neg.add(i);
            }
            else if(i>0){
                pos.add(i);
            }
        }
        Arrays.sort(nums);
         neg.sort((a, b) -> Math.abs(a) - Math.abs(b));
        if(neg.size()%2!=0){
            neg.remove(0);
        }
        if(pos.isEmpty() && neg.isEmpty()){
            int m=nums[0];
            for(int x:nums){
                m=Math.max(m,x);
            }
            return m;
        }
        long prod=1;
        for(int x:neg){
            prod*=x;

        }
        for(int x:pos){
            prod*=x;
        }
        return prod;



    }
}
