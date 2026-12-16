package leetcode.binary_search.lc_3134_find_the_median_of_the_uniqueness_array.java;

// Problem: Find the Median of the Uniqueness Array
// Approach 2/3: Java | Explained | Sliding Window + Binary search
// Source: https://leetcode.com/problems/find-the-median-of-the-uniqueness-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3134 - Find the Median of the Uniqueness Array (Hard)
 *
 * You are given an integer array nums. The uniqueness array of nums is the sorted array that contains the
 * number of distinct elements of all the subarrays of nums. In other words, it is a sorted array consisting
 * of distinct(nums[i..j]), for all 0 <= i <= j < nums.length.
 *
 * Here, distinct(nums[i..j]) denotes the number of distinct elements in the subarray that starts at index i
 * and ends at index j.
 *
 * Return the median of the uniqueness array of nums.
 *
 * Note that the median of an array is defined as the middle element of the array when it is sorted in non-
 * decreasing order. If there are two choices for a median, the smaller of the two values is taken.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3]
 *
 * Output: 1
 *
 * Explanation:
 *
 * The uniqueness array of nums is [distinct(nums[0..0]), distinct(nums[1..1]), distinct(nums[2..2]),
 * distinct(nums[0..1]), distinct(nums[1..2]), distinct(nums[0..2])] which is equal to [1, 1, 1, 2, 2, 3].
 * The uniqueness array has a median of 1. Therefore, the answer is 1.
 *
 * Example 2:
 *
 * Input: nums = [3,4,3,4,5]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The uniqueness array of nums is [1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3]. The uniqueness array has a
 * median of 2. Therefore, the answer is 2.
 *
 * Example 3:
 *
 * Input: nums = [4,3,5,4]
 *
 * Output: 2
 *
 * Explanation:
 *
 * The uniqueness array of nums is [1, 1, 1, 1, 2, 2, 2, 3, 3, 3]. The uniqueness array has a median of 2.
 * Therefore, the answer is 2.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^5
 */
public class Solution3134_FindTheMedianOfTheUniquenessArray_Approach2 {
    int len;

    public int medianOfUniquenessArray(int[] nums) {
        this.len = nums.length;
        long totalSubarrays = (long) len * (len + 1) / 2; // total number of subarrays

        int left = 1, right = len;
        // Binary search on the uniqueness value
        while (left < right) {
            int mid = (left + right) / 2;
            // Check if count of subarrays with uniqueness ≤ mid is at least half
            if (countSubarraysWithAtMost(nums, mid) * 2 >= totalSubarrays) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return left;
    }

    // Helper to count subarrays where distinct elements ≤ target
    private long countSubarraysWithAtMost(int[] nums, int target) {
        int left = 0, right = 0;
        HashMap<Integer, Integer> freq = new HashMap<>();
        long count = 0;

        while (right < len) {
            // Increment frequency of current element
            freq.put(nums[right], freq.getOrDefault(nums[right], 0) + 1);

            // If distinct count exceeds target, shrink from left
            while (freq.size() > target) {
                freq.put(nums[left], freq.get(nums[left]) - 1);
                if (freq.get(nums[left]) == 0) {
                    freq.remove(nums[left]);
                }
                left++;
            }

            // Add number of valid subarrays ending at right
            count += right - left + 1;
            right++;
        }
        return count;
    }
}
