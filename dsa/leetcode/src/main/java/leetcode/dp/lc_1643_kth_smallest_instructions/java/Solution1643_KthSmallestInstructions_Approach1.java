package leetcode.dp.lc_1643_kth_smallest_instructions.java;

// Problem: Kth Smallest Instructions
// Approach 1/2: 100% Beats | Easy & Simple JAVA Solution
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
public class Solution1643_KthSmallestInstructions_Approach1 {
    public String kthSmallestPath(int[] destination, int k) {
        int v = destination[0];  // number of vertical moves needed
        int h = destination[1];  // number of horizontal moves needed
        int totalLen = v + h;    // total length of the path
        
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < totalLen; i++) {
            // Calculate remaining positions to fill
            int remainingLen = totalLen - i - 1;
            
            if (h > 0) {  // if we can still go horizontal
                // Calculate number of combinations if we put 'H' here
                // This represents number of paths lexicographically smaller than putting 'V'
                long combinations = combination(remainingLen, v);
                
                if (combinations >= k) {
                    result.append('H');
                    h--;
                } else {
                    result.append('V');
                    v--;
                    k -= combinations;
                }
            } else {
                result.append('V');
                v--;
            }
        }
        
        return result.toString();
    }
    
    private long combination(int n, int r) {
        if (r > n) return 0;
        if (r == 0 || r == n) return 1;
        
        r = Math.min(r, n - r); // optimize by using the smaller value
        long result = 1;

        //nCr=n!/(r!*(n-r)!)=((n-1+1)*(n-2+1)*...(n-r+1))/r!
        
        for (int i = 1; i <= r; i++) {
            result *= (n - i + 1);
            result /= i;
        }     
        return result;
    }
}
