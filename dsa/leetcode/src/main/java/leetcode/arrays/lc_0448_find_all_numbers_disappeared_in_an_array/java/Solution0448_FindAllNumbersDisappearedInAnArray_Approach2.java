package leetcode.arrays.lc_0448_find_all_numbers_disappeared_in_an_array.java;

// Problem: Find All Numbers Disappeared in an Array
// Approach 2/3: Find All Numbers Disappeared in an Array - c0dewithd
// Source: https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #448 - Find All Numbers Disappeared in an Array (Easy)
 *
 * Given an array nums of n integers where nums[i] is in the range [1, n], return an array of all the
 * integers in the range [1, n] that do not appear in nums.
 *
 * Example 1:
 *
 * Input: nums = [4,3,2,7,8,2,3,1]
 * Output: [5,6]
 *
 * Example 2:
 *
 * Input: nums = [1,1]
 * Output: [2]
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= n <= 10^5
 *
 * - 1 <= nums[i] <= n
 *
 * Follow up: Could you do it without extra space and in O(n) runtime? You may assume the returned list does
 * not count as extra space.
 */
public class Solution0448_FindAllNumbersDisappearedInAnArray_Approach2 {
  public List<Integer> findDisappearedNumbers(int[] nums) {
    List<Integer> ans = new ArrayList<>();

    for (final int num : nums) {
      final int index = Math.abs(num) - 1;
      nums[index] = -Math.abs(nums[index]);
    }

    for (int i = 0; i < nums.length; ++i)
      if (nums[i] > 0)
        ans.add(i + 1);

    return ans;
  }
}
