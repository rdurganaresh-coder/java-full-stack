package leetcode.two_pointers.lc_3254_find_the_power_of_k_size_subarrays_i.java;

// Problem: Find the Power of K-Size Subarrays I
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/find-the-power-of-k-size-subarrays-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3254 - Find the Power of K-Size Subarrays I (Medium)
 *
 * You are given an array of integers nums of length n and a positive integer k.
 *
 * The power of an array is defined as:
 *
 * - Its maximum element if all of its elements are consecutive and sorted in ascending order.
 *
 * - -1 otherwise.
 *
 * You need to find the power of all subarrays of nums of size k.
 *
 * Return an integer array results of size n - k + 1, where results[i] is the power of nums[i..(i + k - 1)].
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4,3,2,5], k = 3
 *
 * Output: [3,4,-1,-1,-1]
 *
 * Explanation:
 *
 * There are 5 subarrays of nums of size 3:
 *
 * - [1, 2, 3] with the maximum element 3.
 *
 * - [2, 3, 4] with the maximum element 4.
 *
 * - [3, 4, 3] whose elements are not consecutive.
 *
 * - [4, 3, 2] whose elements are not sorted.
 *
 * - [3, 2, 5] whose elements are not consecutive.
 *
 * Example 2:
 *
 * Input: nums = [2,2,2,2,2], k = 4
 *
 * Output: [-1,-1]
 *
 * Example 3:
 *
 * Input: nums = [3,2,3,2,3,2], k = 2
 *
 * Output: [-1,3,-1,3,-1]
 *
 * Constraints:
 *
 * - 1 <= n == nums.length <= 500
 *
 * - 1 <= nums[i] <= 10^5
 *
 * - 1 <= k <= n
 */
public class Solution3254_FindThePowerOfKSizeSubarraysI_Approach2 {

    public int[] resultsArray(int[] nums, int k) {
        int length = nums.length;
        int[] result = new int[length - k + 1];
        Deque<Integer> indexDeque = new ArrayDeque<>();

        for (int currentIndex = 0; currentIndex < length; currentIndex++) {
            // Remove elements that are out of the window
            if (
                !indexDeque.isEmpty() &&
                indexDeque.peekFirst() < currentIndex - k + 1
            ) {
                indexDeque.pollFirst();
            }

            // Check if current element breaks the consecutive and sorted condition
            if (
                !indexDeque.isEmpty() &&
                nums[currentIndex] != nums[currentIndex - 1] + 1
            ) {
                indexDeque.clear(); // Invalidate the entire deque if condition breaks
            }

            // Add current element index to the deque
            indexDeque.offerLast(currentIndex);

            // Check if the window is of size k and update result
            if (currentIndex >= k - 1) {
                if (indexDeque.size() == k) { // Valid window of size k
                    result[currentIndex - k + 1] = nums[indexDeque.peekLast()];
                } else {
                    result[currentIndex - k + 1] = -1; // Not valid, return -1
                }
            }
        }

        return result;
    }
}
