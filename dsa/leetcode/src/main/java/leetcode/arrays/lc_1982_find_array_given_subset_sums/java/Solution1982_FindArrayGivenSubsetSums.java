package leetcode.arrays.lc_1982_find_array_given_subset_sums.java;

// Problem: Find Array Given Subset Sums
// Approach 1/1: 1982. Find Array Given Subset Sums
// Source: https://leetcode.com/problems/find-array-given-subset-sums/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1982 - Find Array Given Subset Sums (Hard)
 *
 * You are given an integer n representing the length of an unknown array that you are trying to recover.
 * You are also given an array sums containing the values of all 2^n subset sums of the unknown array (in no
 * particular order).
 *
 * Return the array ans of length n representing the unknown array. If multiple answers exist, return any of
 * them.
 *
 * An array sub is a subset of an array arr if sub can be obtained from arr by deleting some (possibly zero
 * or all) elements of arr. The sum of the elements in sub is one possible subset sum of arr. The sum of an
 * empty array is considered to be 0.
 *
 * Note: Test cases are generated such that there will always be at least one correct answer.
 *
 * Example 1:
 *
 * Input: n = 3, sums = [-3,-2,-1,0,0,1,2,3]
 * Output: [1,2,-3]
 * Explanation: [1,2,-3] is able to achieve the given subset sums:
 * - []: sum is 0
 * - [1]: sum is 1
 * - [2]: sum is 2
 * - [1,2]: sum is 3
 * - [-3]: sum is -3
 * - [1,-3]: sum is -2
 * - [2,-3]: sum is -1
 * - [1,2,-3]: sum is 0
 * Note that any permutation of [1,2,-3] and also any permutation of [-1,-2,3] will also be accepted.
 *
 * Example 2:
 *
 * Input: n = 2, sums = [0,0,0,0]
 * Output: [0,0]
 * Explanation: The only correct answer is [0,0].
 *
 * Example 3:
 *
 * Input: n = 4, sums = [0,0,5,5,4,-1,4,9,9,-1,4,3,4,8,3,8]
 * Output: [0,-1,4,5]
 * Explanation: [0,-1,4,5] is able to achieve the given subset sums.
 *
 * Constraints:
 *
 * - 1 <= n <= 15
 *
 * - sums.length == 2^n
 *
 * - -10^4 <= sums[i] <= 10^4
 */
public class Solution1982_FindArrayGivenSubsetSums {
    public int[] recoverArray(int n, int[] sums) {
        Arrays.sort(sums);
        int size = sums.length;
        int[] answer = new int[n];
        int[] lowerHalf = new int[size / 2];
        int[] upperHalf = new int[size / 2];

        for (int i = 0; i < n; i++) {
            int diffValue = sums[1] - sums[0];
            int zeroDetected = 0;
            int leftIndex = -1;
            int rightIndex = -1;
            int indexPointer = 0;

            for (int j = 0; j < size; j++) {
                if (indexPointer <= rightIndex && upperHalf[indexPointer] == sums[j]) {
                    indexPointer++;
                } else {
                    if (sums[j] == 0) zeroDetected = 1;
                    lowerHalf[++leftIndex] = sums[j];
                    upperHalf[++rightIndex] = sums[j] + diffValue;
                }
            }

            if (zeroDetected == 1) {
                answer[i] = diffValue;
                sums = lowerHalf;
            } else {
                answer[i] = -diffValue;
                sums = upperHalf;
            }

            size /= 2;
        }

        return answer;
    }
}
