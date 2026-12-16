package leetcode.heaps.lc_2454_next_greater_element_iv.java;

// Problem: Next Greater Element IV
// Approach 1/3: Its is similar to find a first greater element ......
// Source: https://leetcode.com/problems/next-greater-element-iv/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2454 - Next Greater Element IV (Hard)
 *
 * You are given a 0-indexed array of non-negative integers nums. For each integer in nums, you must find
 * its respective second greater integer.
 *
 * The second greater integer of nums[i] is nums[j] such that:
 *
 * - j > i
 *
 * - nums[j] > nums[i]
 *
 * - There exists exactly one index k such that nums[k] > nums[i] and i < k < j.
 *
 * If there is no such nums[j], the second greater integer is considered to be -1.
 *
 * - For example, in the array [1, 2, 4, 3], the second greater integer of 1 is 4, 2 is 3, and that of 3 and
 * 4 is -1.
 *
 * Return an integer array answer, where answer[i] is the second greater integer of nums[i].
 *
 * Example 1:
 *
 * Input: nums = [2,4,0,9,6]
 * Output: [9,6,6,-1,-1]
 * Explanation:
 * 0th index: 4 is the first integer greater than 2, and 9 is the second integer greater than 2, to the
 * right of 2.
 * 1st index: 9 is the first, and 6 is the second integer greater than 4, to the right of 4.
 * 2nd index: 9 is the first, and 6 is the second integer greater than 0, to the right of 0.
 * 3rd index: There is no integer greater than 9 to its right, so the second greater integer is considered
 * to be -1.
 * 4th index: There is no integer greater than 6 to its right, so the second greater integer is considered
 * to be -1.
 * Thus, we return [9,6,6,-1,-1].
 *
 * Example 2:
 *
 * Input: nums = [3,3]
 * Output: [-1,-1]
 * Explanation:
 * We return [-1,-1] since neither integer has any integer greater than it.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 0 <= nums[i] <= 10^9
 */
public class Solution2454_NextGreaterElementIv_Approach1 {
    public int[] secondGreaterElement(int[] nums) {
        int n=nums.length;
        int[] ans=new int[nums.length];
        Arrays.fill(ans,-1);
        Stack<Integer> s1=new Stack<>();
        Stack<Integer> s2=new Stack<>();
        for(int i=0;i<n;i++){
            while(!s2.isEmpty() && nums[s2.peek()]<nums[i]){
                ans[s2.pop()]=nums[i];
            }
            Stack<Integer> temp =new Stack<>();
            while(!s1.isEmpty() && nums[s1.peek()]<nums[i]){
                temp.push(s1.pop());
            }
            while(!temp.isEmpty()){
                s2.push(temp.pop());
            }
            s1.push(i);
        }
        return ans;
    }
}
