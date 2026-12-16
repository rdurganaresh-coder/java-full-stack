package leetcode.binary_search.lc_0287_find_the_duplicate_number.java;

// Problem: Find the Duplicate Number
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/find-the-duplicate-number/

import java.util.*;

//Fast and slow pointer approach
// Time Complexity: O(n)
// Space Complexity: O(1)

/**
 * [PROBLEM STATEMENT]
 * #287 - Find the Duplicate Number (Medium)
 *
 * Given an array of integers nums containing n + 1 integers where each integer is in the range [1, n] inclusive.
 *
 * There is only one repeated number in nums, return this repeated number.
 *
 * You must solve the problem without modifying the array nums and using only constant extra space.
 *
 * Example 1:
 *
 * Input: nums = [1,3,4,2,2]
 * Output: 2
 *
 * Example 2:
 *
 * Input: nums = [3,1,3,4,2]
 * Output: 3
 *
 * Example 3:
 *
 * Input: nums = [3,3,3,3,3]
 * Output: 3
 *
 * Constraints:
 *
 * - 1 <= n <= 10^5
 *
 * - nums.length == n + 1
 *
 * - 1 <= nums[i] <= n
 *
 * - All the integers in nums appear only once except for precisely one integer which appears two or more times.
 *
 * Follow up:
 *
 * - How can we prove that at least one duplicate number must exist in nums?
 *
 * - Can you solve the problem in linear runtime complexity?
 */
public class Solution0287_FindTheDuplicateNumber_Approach2 {
    public int findDuplicate(int[] nums) {
        int slow = 0;
        int fast = 0;

        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        }

        while (slow != fast);

        int slow2 = 0;

        do {
            slow = nums[slow];
            slow2 = nums[slow2];
        }

        while (slow != slow2);

        return slow2;
    }
}
