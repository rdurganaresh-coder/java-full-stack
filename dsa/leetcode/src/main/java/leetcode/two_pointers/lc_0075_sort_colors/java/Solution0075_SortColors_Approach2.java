package leetcode.two_pointers.lc_0075_sort_colors.java;

// Problem: Sort Colors
// Approach 2/3: 【Video】2 solutions with frequency or 3 pointers
// Source: https://leetcode.com/problems/sort-colors/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #75 - Sort Colors (Medium)
 *
 * You are given an array nums with n objects colored red, white, or blue, sort them in-place so that
 * objects of the same color are adjacent, with the colors in the order red, white, and blue.
 *
 * We will use the integers 0, 1, and 2 to represent the color red, white, and blue, respectively.
 *
 * You must solve this problem without using the library's sort function.
 *
 * Example 1:
 *
 * Input: nums = [2,0,2,1,1,0]
 *
 * Output: [0,0,1,1,2,2]
 *
 * Explanation:
 *
 * The array has two 0s, two 1s, and two 2s. Sorting them in-place places all 0s first, then all 1s, then all 2s.
 *
 * Example 2:
 *
 * Input: nums = [2,0,1]
 *
 * Output: [0,1,2]
 *
 * Explanation:
 *
 * The array has one each of 0, 1, and 2, arranged in-place in the order 0, 1, 2.
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= n <= 300
 *
 * - nums[i] is either 0, 1, or 2.
 *
 * Follow up: Could you come up with a one-pass algorithm using only constant extra space?
 */
public class Solution0075_SortColors_Approach2 {
    public void sortColors(int[] nums) {
        HashMap<Integer, Integer> count = new HashMap<>();
        count.put(0, 0);
        count.put(1, 0);
        count.put(2, 0);

        for (int num : nums) {
            count.put(num, count.get(num) + 1);
        }

        int idx = 0;
        for (int color = 0; color < 3; color++) {
            int freq = count.get(color);
            for (int j = 0; j < freq; j++) {
                nums[idx] = color;
                idx++;
            }
        }        
    }
}
