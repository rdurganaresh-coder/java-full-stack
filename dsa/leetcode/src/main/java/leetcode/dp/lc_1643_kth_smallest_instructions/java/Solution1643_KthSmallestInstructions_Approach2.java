package leetcode.dp.lc_1643_kth_smallest_instructions.java;

// Problem: Kth Smallest Instructions
// Approach 2/2: C++/Java] K-th Smallest Lexicographical Path | Combinatorics + Greedy | O(m+n) | Beats 100%
// Source: https://leetcode.com/problems/kth-smallest-instructions/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1643 - Kth Smallest Instructions (Hard)
 *
 * Bob is standing at cell (0, 0), and he wants to reach destination: (row, column). He can only travel
 * right and down. You are going to help Bob by providing instructions for him to reach destination.
 *
 * The instructions are represented as a string, where each character is either:
 *
 * - 'H', meaning move horizontally (go right), or
 *
 * - 'V', meaning move vertically (go down).
 *
 * Multiple instructions will lead Bob to destination. For example, if destination is (2, 3), both "HHHVV"
 * and "HVHVH" are valid instructions.
 *
 * However, Bob is very picky. Bob has a lucky number k, and he wants the k^th lexicographically smallest
 * instructions that will lead him to destination. k is 1-indexed.
 *
 * Given an integer array destination and an integer k, return the k^th lexicographically smallest
 * instructions that will take Bob to destination.
 *
 * Example 1:
 *
 * Input: destination = [2,3], k = 1
 * Output: "HHHVV"
 * Explanation: All the instructions that reach (2, 3) in lexicographic order are as follows:
 * ["HHHVV", "HHVHV", "HHVVH", "HVHHV", "HVHVH", "HVVHH", "VHHHV", "VHHVH", "VHVHH", "VVHHH"].
 *
 * Example 2:
 *
 * Input: destination = [2,3], k = 2
 * Output: "HHVHV"
 *
 * Example 3:
 *
 * Input: destination = [2,3], k = 3
 * Output: "HHVVH"
 *
 * Constraints:
 *
 * - destination.length == 2
 *
 * - 1 <= row, column <= 15
 *
 * - 1 <= k <= nCr(row + column, row), where nCr(a, b) denotes a choose b.
 */
public class Solution1643_KthSmallestInstructions_Approach2 {
    private long C(int n, int r) {
        if (r < 0 || r > n) return 0;
        long res = 1;
        r = Math.min(r, n - r);
        for (int i = 1; i <= r; i++) {
            res = res * (n - r + i) / i;
        }
        return res;
    }

    public String kthSmallestPath(int[] destination, int k) {
        int rows = destination[0];
        int cols = destination[1];
        int n = rows + cols;

        int cntH = cols, cntV = rows;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < n; i++) {
            if (cntH > 0) {
                long num = C(n - i - 1, cntH - 1);
                if (k <= num) {
                    sb.append('H');
                    cntH--;
                } else {
                    sb.append('V');
                    k -= num;
                    cntV--;
                }
            } else {
                sb.append('V');
                cntV--;
            }
        }
        return sb.toString();
    }
}
