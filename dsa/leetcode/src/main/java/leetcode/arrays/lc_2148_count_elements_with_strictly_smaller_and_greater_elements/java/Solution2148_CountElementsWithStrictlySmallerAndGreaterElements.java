package leetcode.arrays.lc_2148_count_elements_with_strictly_smaller_and_greater_elements.java;

// Problem: Count Elements With Strictly Smaller and Greater Elements
// Approach 1/1: ✅ Java ✅| Easisest Solution🔥🔥✅💯
// Source: https://leetcode.com/problems/count-elements-with-strictly-smaller-and-greater-elements/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2148 - Count Elements With Strictly Smaller and Greater Elements (Easy)
 *
 * Given an integer array nums, return the number of elements that have both a strictly smaller and a
 * strictly greater element appear in nums.
 *
 * Example 1:
 *
 * Input: nums = [11,7,2,15]
 * Output: 2
 * Explanation: The element 7 has the element 2 strictly smaller than it and the element 11 strictly greater
 * than it.
 * Element 11 has element 7 strictly smaller than it and element 15 strictly greater than it.
 * In total there are 2 elements having both a strictly smaller and a strictly greater element appear in nums.
 *
 * Example 2:
 *
 * Input: nums = [-3,3,3,90]
 * Output: 2
 * Explanation: The element 3 has the element -3 strictly smaller than it and the element 90 strictly
 * greater than it.
 * Since there are two elements with the value 3, in total there are 2 elements having both a strictly
 * smaller and a strictly greater element appear in nums.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 100
 *
 * - -10^5 <= nums[i] <= 10^5
 */
public class Solution2148_CountElementsWithStrictlySmallerAndGreaterElements {
    public int countElements(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        
        if (n < 3) return 0;
        
        int count = 0;        
        for (int i = 1; i < n - 1; i++) {
            if (nums[i] > nums[0] && nums[i] < nums[n - 1]) {
                count++;
            }
        }
        
        return count;
    }
}
