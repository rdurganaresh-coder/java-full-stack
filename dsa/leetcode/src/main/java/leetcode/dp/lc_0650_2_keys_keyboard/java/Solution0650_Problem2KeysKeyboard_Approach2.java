package leetcode.dp.lc_0650_2_keys_keyboard.java;

// Problem: 2 Keys Keyboard
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/2-keys-keyboard/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #650 - 2 Keys Keyboard (Medium)
 *
 * There is only one character 'A' on the screen of a notepad. You can perform one of two operations on this
 * notepad for each step:
 *
 * - Copy All: You can copy all the characters present on the screen (a partial copy is not allowed).
 *
 * - Paste: You can paste the characters which are copied last time.
 *
 * Given an integer n, return the minimum number of operations to get the character 'A' exactly n times on
 * the screen.
 *
 * Example 1:
 *
 * Input: n = 3
 * Output: 3
 * Explanation: Initially, we have one character 'A'.
 * In step 1, we use Copy All operation.
 * In step 2, we use Paste operation to get 'AA'.
 * In step 3, we use Paste operation to get 'AAA'.
 *
 * Example 2:
 *
 * Input: n = 1
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= n <= 1000
 */
public class Solution0650_Problem2KeysKeyboard_Approach2 {

    int n;

    public int minSteps(int n) {
        if (n == 1) return 0;
        this.n = n;

        int[][] memo = new int[n + 1][n / 2 + 1];
        return 1 + minStepsHelper(1, 1, memo);
    }

    private int minStepsHelper(int currLen, int pasteLen, int[][] memo) {
        if (currLen == n) return 0;
        if (currLen > n) return 1000;

        // return result if it has been calculated already
        if (memo[currLen][pasteLen] != 0) return memo[currLen][pasteLen];

        int opt1 = 1 + minStepsHelper(currLen + pasteLen, pasteLen, memo);
        int opt2 = 2 + minStepsHelper(currLen * 2, currLen, memo);
        memo[currLen][pasteLen] = Math.min(opt1, opt2);
        return memo[currLen][pasteLen];
    }
}
