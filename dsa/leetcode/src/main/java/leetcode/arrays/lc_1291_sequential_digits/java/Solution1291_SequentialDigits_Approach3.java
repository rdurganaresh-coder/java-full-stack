package leetcode.arrays.lc_1291_sequential_digits.java;

// Problem: Sequential Digits
// Approach 3/3: ✅✅Beats 100.00% | Enumeration + Sorting | O(1)
// Source: https://leetcode.com/problems/sequential-digits/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1291 - Sequential Digits (Medium)
 *
 * An integer has sequential digits if and only if each digit in the number is one more than the previous digit.
 *
 * Return a sorted list of all the integers in the range [low, high] inclusive that have sequential digits.
 *
 * Example 1:
 *
 * Input: low = 100, high = 300
 * Output: [123,234]
 *
 * Example 2:
 *
 * Input: low = 1000, high = 13000
 * Output: [1234,2345,3456,4567,5678,6789,12345]
 *
 * Constraints:
 *
 * - 10 <= low <= high <= 10^9
 */
public class Solution1291_SequentialDigits_Approach3 {
    public List<Integer> sequentialDigits(int low, int high) {
        List<Integer> res = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            int num = i;
            for (int j = i + 1; j <= 9; j++) {
                num = num * 10 + j;
                if (num >= low && num <= high)
                    res.add(num);
            }
        }
        Collections.sort(res);
        return res;
    }
}
