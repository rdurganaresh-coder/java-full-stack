package leetcode.heaps.lc_0786_k_th_smallest_prime_fraction.java;

// Problem: K-th Smallest Prime Fraction
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/k-th-smallest-prime-fraction/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #786 - K-th Smallest Prime Fraction (Medium)
 *
 * You are given a sorted integer array arr containing 1 and prime numbers, where all the integers of arr
 * are unique. You are also given an integer k.
 *
 * For every i and j where 0 <= i < j < arr.length, we consider the fraction arr[i] / arr[j].
 *
 * Return the k^th smallest fraction considered. Return your answer as an array of integers of size 2, where
 * answer[0] == arr[i] and answer[1] == arr[j].
 *
 * Example 1:
 *
 * Input: arr = [1,2,3,5], k = 3
 * Output: [2,5]
 * Explanation: The fractions to be considered in sorted order are:
 * 1/5, 1/3, 2/5, 1/2, 3/5, and 2/3.
 * The third fraction is 2/5.
 *
 * Example 2:
 *
 * Input: arr = [1,7], k = 1
 * Output: [1,7]
 *
 * Constraints:
 *
 * - 2 <= arr.length <= 1000
 *
 * - 1 <= arr[i] <= 3 * 10^4
 *
 * - arr[0] == 1
 *
 * - arr[i] is a prime number for i > 0.
 *
 * - All the numbers of arr are unique and sorted in strictly increasing order.
 *
 * - 1 <= k <= arr.length * (arr.length - 1) / 2
 *
 * Follow up: Can you solve the problem with better than O(n^2) complexity?
 */
public class Solution0786_KThSmallestPrimeFraction_Approach2 {
    public int[] kthSmallestPrimeFraction(int[] arr, int k) {
        // Create a priority queue to store pairs of fractions
        PriorityQueue<double[]> pq = new PriorityQueue<>((a, b) -> Double.compare(b[0], a[0]));

        // Push the fractions formed by dividing each element by
        // the largest element into the priority queue
        for (int i = 0; i < arr.length - 1; i++) {
            pq.offer(new double[] {
                -1.0 * arr[i] / arr[arr.length - 1], 
                i, 
                arr.length - 1
            });
        }

        // Iteratively remove the top element (smallest fraction) 
        // and replace it with the next smallest fraction
        while (--k > 0) {
            double[] cur = pq.poll();
            int numeratorIndex = (int) cur[1];
            int denominatorIndex = (int) cur[2] - 1;
            if (denominatorIndex > numeratorIndex) {
                pq.offer(new double[] {
                        -1.0 * arr[numeratorIndex] / arr[denominatorIndex], 
                        numeratorIndex, 
                        denominatorIndex
                });
            }
        }

        // Retrieve the kth smallest fraction from 
        // the top of the priority queue
        double[] result = pq.poll();
        return new int[]{arr[(int) result[1]], arr[(int) result[2]]};
    }
}
