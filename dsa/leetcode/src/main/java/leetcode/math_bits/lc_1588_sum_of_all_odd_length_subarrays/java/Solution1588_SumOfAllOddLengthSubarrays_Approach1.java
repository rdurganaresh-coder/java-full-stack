package leetcode.math_bits.lc_1588_sum_of_all_odd_length_subarrays.java;

// Problem: Sum of All Odd Length Subarrays
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/sum-of-all-odd-length-subarrays/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1588 - Sum of All Odd Length Subarrays (Easy)
 *
 * Given an array of positive integers arr, return the sum of all possible odd-length subarrays of arr.
 *
 * A subarray is a contiguous subsequence of the array.
 *
 * Example 1:
 *
 * Input: arr = [1,4,2,5,3]
 * Output: 58
 * Explanation: The odd-length subarrays of arr and their sums are:
 * [1] = 1
 * [4] = 4
 * [2] = 2
 * [5] = 5
 * [3] = 3
 * [1,4,2] = 7
 * [4,2,5] = 11
 * [2,5,3] = 10
 * [1,4,2,5,3] = 15
 * If we add all these together we get 1 + 4 + 2 + 5 + 3 + 7 + 11 + 10 + 15 = 58
 *
 * Example 2:
 *
 * Input: arr = [1,2]
 * Output: 3
 * Explanation: There are only 2 subarrays of odd length, [1] and [2]. Their sum is 3.
 *
 * Example 3:
 *
 * Input: arr = [10,11,12]
 * Output: 66
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 100
 *
 * - 1 <= arr[i] <= 1000
 *
 * Follow up:
 *
 * Could you solve this problem in O(n) time complexity?
 */
public class Solution1588_SumOfAllOddLengthSubarrays_Approach1 {
    public int sumOddLengthSubarrays(int[] arr) {
        int n = arr.length, answer = 0;

        for (int left = 0; left < n; ++left) {
            for (int right = left; right < n; ++right) {
                if ((right - left + 1) % 2 == 1) {
                    int currentSum = 0;
                    for (int index = left; index < right + 1; ++index) {
                        currentSum += arr[index];
                    }
                    answer += currentSum;
                }
            }
        }
        return answer;
    }
}
