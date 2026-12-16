package leetcode.arrays.lc_0217_contains_duplicate.java;

// Problem: Contains Duplicate
// Approach 1/2: 【Video】3 solutions with sorting, set and length
// Source: https://leetcode.com/problems/contains-duplicate/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #217 - Contains Duplicate (Easy)
 *
 * Given an integer array nums, return true if any value appears at least twice in the array, and return
 * false if every element is distinct.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,1]
 *
 * Output: true
 *
 * Explanation:
 *
 * The element 1 occurs at the indices 0 and 3.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4]
 *
 * Output: false
 *
 * Explanation:
 *
 * All elements are distinct.
 *
 * Example 3:
 *
 * Input: nums = [1,1,1,3,3,4,3,2,4,2]
 *
 * Output: true
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^9 <= nums[i] <= 10^9
 */
public class Solution0217_ContainsDuplicate_Approach1 {
    public boolean containsDuplicate(int[] nums) {
        Arrays.sort(nums);
        
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                return true;
            }
        }
        
        return false;        
    }
}
