package leetcode.two_pointers.lc_0922_sort_array_by_parity_ii.java;

// Problem: Sort Array By Parity II
// Approach 2/3: BIT MASKING made easy with VISUALS | Real In-place | Beats 100%
// Source: https://leetcode.com/problems/sort-array-by-parity-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #922 - Sort Array By Parity II (Easy)
 *
 * Given an array of integers nums, half of the integers in nums are odd, and the other half are even.
 *
 * Sort the array so that whenever nums[i] is odd, i is odd, and whenever nums[i] is even, i is even.
 *
 * Return any answer array that satisfies this condition.
 *
 * Example 1:
 *
 * Input: nums = [4,2,5,7]
 * Output: [4,5,2,7]
 * Explanation: [4,7,2,5], [2,5,4,7], [2,7,4,5] would also have been accepted.
 *
 * Example 2:
 *
 * Input: nums = [2,3]
 * Output: [2,3]
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 2 * 10^4
 *
 * - nums.length is even.
 *
 * - Half of the integers in nums are even.
 *
 * - 0 <= nums[i] <= 1000
 *
 * Follow Up: Could you solve it in-place?
 */
public class Solution0922_SortArrayByParityIi_Approach2 {
    public int[] sortArrayByParityII(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            nums[i] = nums[i] << 16;
        }

        int odd = 1;
        int even = 0;

        for (int i = 0; i < n; i++) {
            int val = nums[i] >> 16;
            if ((val & 1) == 1) {
                nums[odd] |= val;
                odd += 2;
            } else {
                nums[even] |= val;
                even += 2;
            }
        }

        for (int i = 0; i < n; i++) {
            nums[i] = nums[i] & 0xFFFF;
        }

        return nums;
    }
}
