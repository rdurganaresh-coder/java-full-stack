package leetcode.binary_search.lc_1539_kth_missing_positive_number.java;

// Problem: Kth Missing Positive Number
// Approach 1/1: Binary Search || O(log N) Beats 100% || Standard Solution || Easy Explanation✅
// Source: https://leetcode.com/problems/kth-missing-positive-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1539 - Kth Missing Positive Number (Easy)
 *
 * Given an array arr of positive integers sorted in a strictly increasing order, and an integer k.
 *
 * Return the k^th positive integer that is missing from this array.
 *
 * Example 1:
 *
 * Input: arr = [2,3,4,7,11], k = 5
 * Output: 9
 * Explanation: The missing positive integers are [1,5,6,8,9,10,12,13,...]. The 5^th missing positive
 * integer is 9.
 *
 * Example 2:
 *
 * Input: arr = [1,2,3,4], k = 2
 * Output: 6
 * Explanation: The missing positive integers are [5,6,7,...]. The 2^nd missing positive integer is 6.
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 1000
 *
 * - 1 <= arr[i] <= 1000
 *
 * - 1 <= k <= 1000
 *
 * - arr[i] < arr[j] for 1 <= i < j <= arr.length
 *
 * Follow up:
 *
 * Could you solve this problem in less than O(n) complexity?
 */
public class Solution1539_KthMissingPositiveNumber {
    public int findKthPositive(int[] arr, int k) {
        int start = 0;
        int end = arr.length - 1;
        
        // Binary Search to find the position where the missing count crosses k
        while (start <= end) {
            int mid = start + (end - start) / 2;
            
            // Calculate how many numbers are missing before the index 'mid'
            // Expected value at index mid is (mid + 1)
            int missingNumbersTillNow = arr[mid] - (mid + 1);
            
            if (missingNumbersTillNow < k) {
                // Not enough missing numbers yet, look to the Right
                start = mid + 1;
            } else {
                // Too many (or exactly k) missing numbers, look to the Left
                end = mid - 1;
            }
        }
        
        // Derivation:
        // The answer is 'k' more than the number of non-missing elements found so far.
        // At the end of the loop, 'start' is the number of elements in the array smaller than the kth missing number.
        // Formula: Result = k + start
        return k + start;
    }
}
