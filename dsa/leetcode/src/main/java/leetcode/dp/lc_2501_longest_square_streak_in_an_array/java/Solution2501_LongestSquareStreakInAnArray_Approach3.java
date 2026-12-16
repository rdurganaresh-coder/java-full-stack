package leetcode.dp.lc_2501_longest_square_streak_in_an_array.java;

// Problem: Longest Square Streak in an Array
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/longest-square-streak-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2501 - Longest Square Streak in an Array (Medium)
 *
 * You are given an integer array nums. A subsequence of nums is called a square streak if:
 *
 * - The length of the subsequence is at least 2, and
 *
 * - after sorting the subsequence, each element (except the first element) is the square of the previous number.
 *
 * Return the length of the longest square streak in nums, or return -1 if there is no square streak.
 *
 * A subsequence is an array that can be derived from another array by deleting some or no elements without
 * changing the order of the remaining elements.
 *
 * Example 1:
 *
 * Input: nums = [4,3,6,16,8,2]
 * Output: 3
 * Explanation: Choose the subsequence [4,16,2]. After sorting it, it becomes [2,4,16].
 * - 4 = 2 * 2.
 * - 16 = 4 * 4.
 * Therefore, [4,16,2] is a square streak.
 * It can be shown that every subsequence of length 4 is not a square streak.
 *
 * Example 2:
 *
 * Input: nums = [2,3,5,6,7]
 * Output: -1
 * Explanation: There is no square streak in nums so return -1.
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 10^5
 *
 * - 2 <= nums[i] <= 10^5
 */
public class Solution2501_LongestSquareStreakInAnArray_Approach3 {

    public int longestSquareStreak(int[] nums) {
        // Map to store the length of square streak for each number
        Map<Integer, Integer> streakLengths = new HashMap<>();

        Arrays.sort(nums);

        for (int number : nums) {
            int root = (int) Math.sqrt(number);

            // Check if the number is a perfect square and its square root is in the map
            if (root * root == number && streakLengths.containsKey(root)) {
                // If so, extend the streak from its square root
                streakLengths.put(number, streakLengths.get(root) + 1);
            } else {
                // Otherwise, start a new streak
                streakLengths.put(number, 1);
            }
        }

        // Find the maximum streak length
        int longestStreak = 0;
        for (int streakLength : streakLengths.values()) {
            longestStreak = Math.max(longestStreak, streakLength);
        }

        // Return -1 if no valid streak found, otherwise return the longest streak
        return longestStreak == 1 ? -1 : longestStreak;
    }
}
