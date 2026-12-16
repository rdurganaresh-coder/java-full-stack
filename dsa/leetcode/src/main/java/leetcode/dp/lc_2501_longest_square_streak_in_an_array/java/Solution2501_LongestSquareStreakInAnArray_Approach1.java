package leetcode.dp.lc_2501_longest_square_streak_in_an_array.java;

// Problem: Longest Square Streak in an Array
// Approach 1/3: Official Editorial #1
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
public class Solution2501_LongestSquareStreakInAnArray_Approach1 {

    public int longestSquareStreak(int[] nums) {
        Arrays.sort(nums);
        // Set to keep track of numbers we've already processed
        Set<Integer> processedNumbers = new HashSet<>();
        int longestStreak = 0;

        // Iterate through each number in the sorted array
        for (int current : nums) {
            // Skip if we've already processed this number
            if (processedNumbers.contains(current)) continue;

            int streak = current;
            int streakLength = 1;

            // Continue the streak as long as we can find the square of the current number
            while (true) {
                // Break if the square would be larger than 10^5 (problem constraint)
                if ((long) streak * (long) streak > 1e5) break;
                // If we find the square, continue the streak
                if (binarySearch(nums, streak * streak)) {
                    streak *= streak;
                    processedNumbers.add(streak);
                    streakLength++;
                } else {
                    break;
                }
            }
            // Update the longest streak if necessary
            longestStreak = Math.max(longestStreak, streakLength);
        }

        // Return -1 if no valid streak found, otherwise return the longest streak
        return longestStreak < 2 ? -1 : longestStreak;
    }

    // Binary search helper function to efficiently find a value in the sorted array
    private boolean binarySearch(int[] nums, int target) {
        if (target < 0) return false;

        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return true;
            if (nums[mid] > target) right = mid - 1;
            else left = mid + 1;
        }

        return false;
    }
}
