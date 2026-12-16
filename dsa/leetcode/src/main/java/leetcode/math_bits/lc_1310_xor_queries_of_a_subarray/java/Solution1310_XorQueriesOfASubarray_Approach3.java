package leetcode.math_bits.lc_1310_xor_queries_of_a_subarray.java;

// Problem: XOR Queries of a Subarray
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/xor-queries-of-a-subarray/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1310 - XOR Queries of a Subarray (Medium)
 *
 * You are given an array arr of positive integers. You are also given the array queries where queries[i] =
 * [left_i, right_i].
 *
 * For each query i compute the XOR of elements from left_i to right_i (that is, arr[left_i] XOR arr[left_i
 * + 1] XOR ... XOR arr[right_i] ).
 *
 * Return an array answer where answer[i] is the answer to the i^th query.
 *
 * Example 1:
 *
 * Input: arr = [1,3,4,8], queries = [[0,1],[1,2],[0,3],[3,3]]
 * Output: [2,7,14,8]
 * Explanation:
 * The binary representation of the elements in the array are:
 * 1 = 0001
 * 3 = 0011
 * 4 = 0100
 * 8 = 1000
 * The XOR values for queries are:
 * [0,1] = 1 xor 3 = 2
 * [1,2] = 3 xor 4 = 7
 * [0,3] = 1 xor 3 xor 4 xor 8 = 14
 * [3,3] = 8
 *
 * Example 2:
 *
 * Input: arr = [4,8,2,10], queries = [[2,3],[1,3],[0,0],[0,3]]
 * Output: [8,0,4,4]
 *
 * Constraints:
 *
 * - 1 <= arr.length, queries.length <= 3 * 10^4
 *
 * - 1 <= arr[i] <= 10^9
 *
 * - queries[i].length == 2
 *
 * - 0 <= left_i <= right_i < arr.length
 */
public class Solution1310_XorQueriesOfASubarray_Approach3 {

    public int[] xorQueries(int[] arr, int[][] queries) {
        List<Integer> result = new ArrayList<>();

        // Step 1: Convert arr into an in-place prefix XOR array
        for (int i = 1; i < arr.length; ++i) {
            arr[i] ^= arr[i - 1];
        }

        // Step 2: Resolve each query using the prefix XOR array
        for (int[] q : queries) {
            if (q[0] > 0) {
                result.add(arr[q[0] - 1] ^ arr[q[1]]);
            } else {
                result.add(arr[q[1]]);
            }
        }

        return result.stream().mapToInt(i -> i).toArray();
    }
}
