package leetcode.two_pointers.lc_2962_count_subarrays_where_max_element_appears_at_least_k_times.java;

// Problem: Count Subarrays Where Max Element Appears at Least K Times
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/count-subarrays-where-max-element-appears-at-least-k-times/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2962 - Count Subarrays Where Max Element Appears at Least K Times (Medium)
 *
 * You are given an integer array nums and a positive integer k.
 *
 * Return the number of subarrays where the maximum element of nums appears at least k times in that subarray.
 *
 * A subarray is a contiguous sequence of elements within an array.
 *
 * Example 1:
 *
 * Input: nums = [1,3,2,3,3], k = 2
 * Output: 6
 * Explanation: The subarrays that contain the element 3 at least 2 times are: [1,3,2,3], [1,3,2,3,3],
 * [3,2,3], [3,2,3,3], [2,3,3] and [3,3].
 *
 * Example 2:
 *
 * Input: nums = [1,4,2,1], k = 3
 * Output: 0
 * Explanation: No subarray contains the element 4 at least 3 times.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^6
 *
 * - 1 <= k <= 10^5
 */
public class Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach1 {

    public long countSubarrays(int[] nums, int k) {
        int maxElement = Arrays.stream(nums).max().getAsInt();
        long ans = 0, start = 0;
        int maxElementsInWindow = 0;

        for (int end = 0; end < nums.length; end++) {
            if (nums[end] == maxElement) {
                maxElementsInWindow++;
            }
            while (maxElementsInWindow == k) {
                if (nums[(int) start] == maxElement) {
                    maxElementsInWindow--;
                }
                start++;
            }
            ans += start;
        }
        return ans;
    }
}
