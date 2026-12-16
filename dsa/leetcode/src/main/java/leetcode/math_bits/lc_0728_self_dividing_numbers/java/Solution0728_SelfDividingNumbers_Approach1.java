package leetcode.math_bits.lc_0728_self_dividing_numbers.java;

// Problem: Self Dividing Numbers
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/self-dividing-numbers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #728 - Self Dividing Numbers (Easy)
 *
 * A self-dividing number is a number that is divisible by every digit it contains.
 *
 * - For example, 128 is a self-dividing number because 128 % 1 == 0, 128 % 2 == 0, and 128 % 8 == 0.
 *
 * A self-dividing number is not allowed to contain the digit zero.
 *
 * Given two integers left and right, return a list of all the self-dividing numbers in the range [left,
 * right] (both inclusive).
 *
 * Example 1:
 *
 * Input: left = 1, right = 22
 * Output: [1,2,3,4,5,6,7,8,9,11,12,15,22]
 *
 * Example 2:
 *
 * Input: left = 47, right = 85
 * Output: [48,55,66,77]
 *
 * Constraints:
 *
 * - 1 <= left <= right <= 10^4
 */
public class Solution0728_SelfDividingNumbers_Approach1 {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> ans = new ArrayList();
        for (int n = left; n <= right; ++n) {
            if (selfDividing(n)) {
                ans.add(n);
            }
        }
        return ans;
    }
    public boolean selfDividing(int n) {
        for (char c: String.valueOf(n).toCharArray()) {
            if (c == '0' || (n % (c - '0') > 0)) {
                return false;
            }
        }
        return true;
    }
    /*
    Alternate implementation of selfDividing:
    public boolean selfDividing(int n) {
        int x = n;
        while (x > 0) {
            int d = x % 10;
            if (d == 0 || (n % d) > 0) {
                return false;
            }
            x /= 10;
        }
        return true;
    */
}
