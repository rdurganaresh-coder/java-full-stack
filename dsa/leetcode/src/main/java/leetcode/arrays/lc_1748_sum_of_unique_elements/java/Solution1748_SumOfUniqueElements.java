package leetcode.arrays.lc_1748_sum_of_unique_elements.java;

// Problem: Sum of Unique Elements
// Approach 1/1: 😼 5 Different Approaches
// Source: https://leetcode.com/problems/sum-of-unique-elements/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1748 - Sum of Unique Elements (Easy)
 *
 * You are given an integer array nums. The unique elements of an array are the elements that appear exactly
 * once in the array.
 *
 * Return the sum of all the unique elements of nums.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,2]
 * Output: 4
 * Explanation: The unique elements are [1,3], and the sum is 4.
 *
 * Example 2:
 *
 * Input: nums = [1,1,1,1,1]
 * Output: 0
 * Explanation: There are no unique elements, and the sum is 0.
 *
 * Example 3:
 *
 * Input: nums = [1,2,3,4,5]
 * Output: 15
 * Explanation: The unique elements are [1,2,3,4,5], and the sum is 15.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 100
 *
 * - 1 <= nums[i] <= 100
 */
public class Solution1748_SumOfUniqueElements {
    public int sumOfUnique(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicate = new HashSet<>();
        int r = 0;
        for(int c : nums) {
            if(duplicate.contains(c)) continue;
            if(seen.add(c)) r += c;
            else {
                r -= c;
                duplicate.add(c);
            }
        }
        return r;
    }
}
