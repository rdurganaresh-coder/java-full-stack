package leetcode.heaps.lc_2454_next_greater_element_iv.java;

// Problem: Next Greater Element IV
// Approach 2/3: 2 * Monotonic Decreasing (not strictly) Stack + tempStack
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
public class Solution2454_NextGreaterElementIv_Approach2 {
    public int[] secondGreaterElement(int[] nums) {
        // corner case
        if (nums == null || nums.length == 0) return new int[]{};

        Deque<Integer> mdStack1 = new ArrayDeque<>(); // non-increasing
        Deque<Integer> mdStack2 = new ArrayDeque<>(); // non-increasing

        int[] result = new int[nums.length];
        Arrays.fill(result, -1); // pre-processing

        for (int i = 0; i < nums.length; i++) {
            // Case 1: nums[i] is "second larger"
            // build result by checking mdStack2
            while (
                !mdStack2.isEmpty() && 
                nums[mdStack2.peekLast()] < nums[i]
            ) result[mdStack2.pollLast()] = nums[i];

            // Case 2: nums[i] is first larger
            // check mdStack1, move elements to mdStack2 if needed
            Deque<Integer> tempStack = new ArrayDeque<>();
            while (
                !mdStack1.isEmpty() && 
                nums[mdStack1.peekLast()] < nums[i]
            ) {
                tempStack.offerFirst(mdStack1.pollLast());
            }
            /* All elements in mdStack2 < nums[i] has been removed in Case 1. 
                At this point mdStack2 only contains elements >= nums[i]. 
                We can safely add elements polled from mdStack1 to mdStack2. */
            while (!tempStack.isEmpty())
                mdStack2.offerLast(tempStack.pollFirst());
            
            // offer nums[i] to mdStack1
            mdStack1.offerLast(i);
        }

        return result;
    }
}
