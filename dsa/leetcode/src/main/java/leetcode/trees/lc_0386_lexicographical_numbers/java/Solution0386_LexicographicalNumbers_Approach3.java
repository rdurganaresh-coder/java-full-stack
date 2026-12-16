package leetcode.trees.lc_0386_lexicographical_numbers.java;

// Problem: Lexicographical Numbers
// Approach 3/3: CPP / JAVA / PYTHON ||🫅DFS ||👍100% ||😊easy to understand
// Source: https://leetcode.com/problems/lexicographical-numbers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #386 - Lexicographical Numbers (Medium)
 *
 * Given an integer n, return all the numbers in the range [1, n] sorted in lexicographical order.
 *
 * You must write an algorithm that runs in O(n) time and uses O(1) extra space.
 *
 * Example 1:
 *
 * Input: n = 13
 * Output: [1,10,11,12,13,2,3,4,5,6,7,8,9]
 *
 * Example 2:
 *
 * Input: n = 2
 * Output: [1,2]
 *
 * Constraints:
 *
 * - 1 <= n <= 5 * 10^4
 */
public class Solution0386_LexicographicalNumbers_Approach3 {
    public List<Integer> lexicalOrder(int n) {
        List<Integer> result = new ArrayList<>();
        int count = 1;

        for (int i = 0; i < n; i++) {
            result.add(count);
            if (count * 10 <= n) {
                count *= 10;  // Move to next lexicographical level
            } else {
                if (count >= n) count /= 10;  // Backtrack if needed
                count++;
                while (count % 10 == 0) {
                    count /= 10;  // Skip trailing zeros
                }
            }
        }

        return result;
    }
}
