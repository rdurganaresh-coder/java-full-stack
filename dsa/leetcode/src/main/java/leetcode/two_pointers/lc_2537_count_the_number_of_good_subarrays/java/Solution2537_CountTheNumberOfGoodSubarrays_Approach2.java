package leetcode.two_pointers.lc_2537_count_the_number_of_good_subarrays.java;

// Problem: Count the Number of Good Subarrays
// Approach 2/3: Brute Force/Sliding Window |🚶‍♂️Example Walkthrough | C++ | Python | Java
// Source: https://leetcode.com/problems/count-the-number-of-good-subarrays/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2537 - Count the Number of Good Subarrays (Medium)
 *
 * Given an integer array nums and an integer k, return the number of good subarrays of nums.
 *
 * A subarray arr is good if there are at least k pairs of indices (i, j) such that i < j and arr[i] == arr[j].
 *
 * A subarray is a contiguous non-empty sequence of elements within an array.
 *
 * Example 1:
 *
 * Input: nums = [1,1,1,1,1], k = 10
 * Output: 1
 * Explanation: The only good subarray is the array nums itself.
 *
 * Example 2:
 *
 * Input: nums = [3,1,4,3,2,2,4], k = 2
 * Output: 4
 * Explanation: There are 4 different good subarrays:
 * - [3,1,4,3,2,2] that has 2 pairs.
 * - [3,1,4,3,2,2,4] that has 3 pairs.
 * - [1,4,3,2,2,4] that has 2 pairs.
 * - [4,3,2,2,4] that has 2 pairs.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i], k <= 10^9
 */
public class Solution2537_CountTheNumberOfGoodSubarrays_Approach2 {
    public long countGood(int[] nums, int k) {
        long cnt = 0;
        for (int i = 0; i < nums.length; i++) {
            Map<Integer, Integer> mpp = new HashMap<>();
            long pairs = 0;
            for (int j = i; j < nums.length; j++) {
                pairs += mpp.getOrDefault(nums[j], 0);
                mpp.put(nums[j], mpp.getOrDefault(nums[j], 0) + 1);
                if (pairs >= k) cnt++;
            }
        }
        return cnt;
    }
}
