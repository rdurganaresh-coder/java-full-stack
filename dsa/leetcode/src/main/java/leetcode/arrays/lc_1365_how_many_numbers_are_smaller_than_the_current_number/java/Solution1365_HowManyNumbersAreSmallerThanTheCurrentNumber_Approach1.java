package leetcode.arrays.lc_1365_how_many_numbers_are_smaller_than_the_current_number.java;

// Problem: How Many Numbers Are Smaller Than the Current Number
// Approach 1/2: Fastest Solution || BEATS 100% || Easy-To-Understand ✅
// Source: https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1365 - How Many Numbers Are Smaller Than the Current Number (Easy)
 *
 * Given the array nums, for each nums[i] find out how many numbers in the array are smaller than it. That
 * is, for each nums[i] you have to count the number of valid j's such that j != i and nums[j] < nums[i].
 *
 * Return the answer in an array.
 *
 * Example 1:
 *
 * Input: nums = [8,1,2,2,3]
 * Output: [4,0,1,1,3]
 * Explanation:
 * For nums[0]=8 there exist four smaller numbers than it (1, 2, 2 and 3).
 * For nums[1]=1 does not exist any smaller number than it.
 * For nums[2]=2 there exist one smaller number than it (1).
 * For nums[3]=2 there exist one smaller number than it (1).
 * For nums[4]=3 there exist three smaller numbers than it (1, 2 and 2).
 *
 * Example 2:
 *
 * Input: nums = [6,5,4,8]
 * Output: [2,1,0,3]
 *
 * Example 3:
 *
 * Input: nums = [7,7,7,7]
 * Output: [0,0,0,0]
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 500
 *
 * - 0 <= nums[i] <= 100
 */
public class Solution1365_HowManyNumbersAreSmallerThanTheCurrentNumber_Approach1 {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        // Frequency array for values in range [0, 100].
        // allNums[v] will first store how many times value v appears in nums.
        int[] allNums = new int[101];

        // Result array. res[i] = count of numbers strictly smaller than nums[i].
        int[] res = new int[nums.length];

        // 1) Build frequency counts for each value in nums.
        // After this loop: allNums[v] = number of occurrences of v in nums.
        for (int i = 0; i < nums.length; i++) {
            allNums[nums[i]]++;
        }

        // 2) Convert frequency array into a prefix sum array.
        // After this loop: allNums[v] = number of elements <= v.
        for (int i = 1; i < 101; i++) {
            allNums[i] += allNums[i - 1];
        }

        
        // 3) Compute result
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                // If value is 0, no smaller numbers exist
                res[i] = 0;
            } else {
                // Otherwise, count of numbers strictly less than nums[i]
                res[i] = allNums[nums[i] - 1];
            }
        }
        return res;
    }
}
