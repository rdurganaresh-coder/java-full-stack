package leetcode.two_pointers.lc_2799_count_complete_subarrays_in_an_array.java;

// Problem: Count Complete Subarrays in an Array
// Approach 2/3: O(n²) ➜ O(n) | Sliding Window |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java
// Source: https://leetcode.com/problems/count-complete-subarrays-in-an-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2799 - Count Complete Subarrays in an Array (Medium)
 *
 * You are given an array nums consisting of positive integers.
 *
 * We call a subarray of an array complete if the following condition is satisfied:
 *
 * - The number of distinct elements in the subarray is equal to the number of distinct elements in the
 * whole array.
 *
 * Return the number of complete subarrays.
 *
 * A subarray is a contiguous non-empty part of an array.
 *
 * Example 1:
 *
 * Input: nums = [1,3,1,2,2]
 * Output: 4
 * Explanation: The complete subarrays are the following: [1,3,1,2], [1,3,1,2,2], [3,1,2] and [3,1,2,2].
 *
 * Example 2:
 *
 * Input: nums = [5,5,5,5]
 * Output: 10
 * Explanation: The array consists only of the integer 5, so any subarray is complete. The number of
 * subarrays that we can choose is 10.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - 1 <= nums[i] <= 2000
 */
public class Solution2799_CountCompleteSubarraysInAnArray_Approach2 {
    public int countCompleteSubarrays(int[] nums) {
        int k = (int) Arrays.stream(nums).distinct().count(), res = 0;
        for (int i = 0; i < nums.length; i++) {
            Set<Integer> st = new HashSet<>();
            for (int j = i; j < nums.length; j++) {
                st.add(nums[j]);
                if (st.size() == k) res++;
            }
        }
        return res;
    }
}
