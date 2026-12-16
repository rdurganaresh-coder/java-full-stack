package leetcode.dp.lc_2289_steps_to_make_array_non_decreasing.java;

// Problem: Steps to Make Array Non-decreasing
// Approach 2/2: find brute to optimal solution
// Source: https://leetcode.com/problems/steps-to-make-array-non-decreasing/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2289 - Steps to Make Array Non-decreasing (Medium)
 *
 * You are given a 0-indexed integer array nums. In one step, remove all elements nums[i] where nums[i - 1]
 * > nums[i] for all 0 < i < nums.length.
 *
 * Return the number of steps performed until nums becomes a non-decreasing array.
 *
 * Example 1:
 *
 * Input: nums = [5,3,4,4,7,3,6,11,8,5,11]
 * Output: 3
 * Explanation: The following are the steps performed:
 * - Step 1: [5,3,4,4,7,3,6,11,8,5,11] becomes [5,4,4,7,6,11,11]
 * - Step 2: [5,4,4,7,6,11,11] becomes [5,4,7,11,11]
 * - Step 3: [5,4,7,11,11] becomes [5,7,11,11]
 * [5,7,11,11] is a non-decreasing array. Therefore, we return 3.
 *
 * Example 2:
 *
 * Input: nums = [4,5,7,7,13]
 * Output: 0
 * Explanation: nums is already a non-decreasing array. Therefore, we return 0.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^9
 */
public class Solution2289_StepsToMakeArrayNonDecreasing_Approach2 {
    public int totalSteps(int[] nums) {
        Stack<int[]> st=new Stack<>();
        int ans=0;
        for(int x:nums){
            int steps=0;
            while(!st.isEmpty() && st.peek()[0]<=x){
                steps=Math.max(steps,st.peek()[1]);
                st.pop();
            }
            if(!st.isEmpty()){
                steps++;
            }
            ans=Math.max(ans,steps);
            st.push(new int[]{x,steps});
        }
        return ans;
    }
}
