package leetcode.dp.lc_0650_2_keys_keyboard.java;

// Problem: 2 Keys Keyboard
// Approach 3/3: Official Editorial #3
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
public class Solution0650_Problem2KeysKeyboard_Approach3 {

    public int minSteps(int n) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, 1000);

        // Base case
        dp[1] = 0;
        for (int i = 2; i <= n; i++) {
            for (int j = 1; j <= i / 2; j++) {
                // Copy All and Paste (i-j) / j times
                // for all valid j's
                if (i % j == 0) {
                    dp[i] = Math.min(dp[i], dp[j] + i / j);
                }
            }
        }

        return dp[n];
    }
}
