package leetcode.backtracking.lc_1238_circular_permutation_in_binary_representation.java;

// Problem: Circular Permutation in Binary Representation
// Approach 1/3: GRAY CODE || You need to know this formula to solve this problem
// Source: https://leetcode.com/problems/circular-permutation-in-binary-representation/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1238 - Circular Permutation in Binary Representation (Medium)
 *
 * Given 2 integers n and start. Your task is return any permutation p of (0,1,2.....,2^n -1) such that :
 *
 * - p[0] = start
 *
 * - p[i] and p[i+1] differ by only one bit in their binary representation.
 *
 * - p[0] and p[2^n -1] must also differ by only one bit in their binary representation.
 *
 * Example 1:
 *
 * Input: n = 2, start = 3
 * Output: [3,2,0,1]
 * Explanation: The binary representation of the permutation is (11,10,00,01).
 * All the adjacent element differ by one bit. Another valid permutation is [3,1,0,2]
 *
 * Example 2:
 *
 * Input: n = 3, start = 2
 * Output: [2,6,7,5,4,0,1,3]
 * Explanation: The binary representation of the permutation is (010,110,111,101,100,000,001,011).
 *
 * Constraints:
 *
 * - 1 <= n <= 16
 *
 * - 0 <= start < 2 ^ n
 */
public class Solution1238_CircularPermutationInBinaryRepresentation_Approach1 {
    public List<Integer> circularPermutation(int n, int start) {
        List<Integer> ans = new ArrayList<>();
        int limit = 1 << n;
        int idx = -1;
        for (int i = 0; i < limit; i++) {
            int gray = i ^ (i >> 1);
            if (gray == start) idx = i;
            ans.add(gray);
        }
        int ptr1 = 0, ptr2 = idx;
        while (ptr1 < ptr2) {
            Collections.swap(ans, ptr1, ptr2);
            ptr1++; ptr2--;
        }
        ptr1 = idx + 1; ptr2 = ans.size() - 1;
        while (ptr1 < ptr2) {
            Collections.swap(ans, ptr1, ptr2);
            ptr1++; ptr2--;
        }
        return ans;
    }
}
