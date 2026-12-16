package leetcode.two_pointers.lc_0905_sort_array_by_parity.java;

// Problem: Sort Array By Parity
// Approach 1/2: 【Video】How we think about a solution - One Pointer - Python, JavaScript, Java, C++
// Source: https://leetcode.com/problems/sort-array-by-parity/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #905 - Sort Array By Parity (Easy)
 *
 * Given an integer array nums, move all the even integers at the beginning of the array followed by all the
 * odd integers.
 *
 * Return any array that satisfies this condition.
 *
 * Example 1:
 *
 * Input: nums = [3,1,2,4]
 * Output: [2,4,3,1]
 * Explanation: The outputs [4,2,3,1], [2,4,1,3], and [4,2,1,3] would also be accepted.
 *
 * Example 2:
 *
 * Input: nums = [0]
 * Output: [0]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 5000
 *
 * - 0 <= nums[i] <= 5000
 */
public class Solution0905_SortArrayByParity_Approach1 {
    public int[] sortArrayByParity(int[] nums) {
        int left = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                int temp = nums[left];
                nums[left] = nums[i];
                nums[i] = temp;
                left++;
            }
        }

        return nums;        
    }
}
