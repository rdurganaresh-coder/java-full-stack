package leetcode.dp.lc_3441_minimum_cost_good_caption.java;

// Problem: Minimum Cost Good Caption
// Approach 3/3: First we DP then we build the result
// Source: https://leetcode.com/problems/minimum-cost-good-caption/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3441 - Minimum Cost Good Caption (Hard)
 *
 * You are given a string caption of length n. A good caption is a string where every character appears in
 * groups of at least 3 consecutive occurrences.
 *
 * For example:
 *
 * - "aaabbb" and "aaaaccc" are good captions.
 *
 * - "aabbb" and "ccccd" are not good captions.
 *
 * You can perform the following operation any number of times:
 *
 * Choose an index i (where 0 <= i < n) and change the character at that index to either:
 *
 * - The character immediately before it in the alphabet (if caption[i] != 'a').
 *
 * - The character immediately after it in the alphabet (if caption[i] != 'z').
 *
 * Your task is to convert the given caption into a good caption using the minimum number of operations, and
 * return it. If there are multiple possible good captions, return the lexicographically smallest one among
 * them. If it is impossible to create a good caption, return an empty string "".
 *
 * Example 1:
 *
 * Input: caption = "cdcd"
 *
 * Output: "cccc"
 *
 * Explanation:
 *
 * It can be shown that the given caption cannot be transformed into a good caption with fewer than 2
 * operations. The possible good captions that can be created using exactly 2 operations are:
 *
 * - "dddd": Change caption[0] and caption[2] to their next character 'd'.
 *
 * - "cccc": Change caption[1] and caption[3] to their previous character 'c'.
 *
 * Since "cccc" is lexicographically smaller than "dddd", return "cccc".
 *
 * Example 2:
 *
 * Input: caption = "aca"
 *
 * Output: "aaa"
 *
 * Explanation:
 *
 * It can be proven that the given caption requires at least 2 operations to be transformed into a good
 * caption. The only good caption that can be obtained with exactly 2 operations is as follows:
 *
 * - Operation 1: Change caption[1] to 'b'. caption = "aba".
 *
 * - Operation 2: Change caption[1] to 'a'. caption = "aaa".
 *
 * Thus, return "aaa".
 *
 * Example 3:
 *
 * Input: caption = "bc"
 *
 * Output: ""
 *
 * Explanation:
 *
 * It can be shown that the given caption cannot be converted to a good caption by using any number of
 * operations.
 *
 * Constraints:
 *
 * - 1 <= caption.length <= 5 * 10^4
 *
 * - caption consists only of lowercase English letters.
 */
public class Solution3441_MinimumCostGoodCaption_Approach3 {
    public String minCostGoodCaption(String caption) {
        if (caption.length() < 3) {
            return "";
        }
        char[] arr = caption.toCharArray();
        State[] dp = new State[arr.length];
        State state = go(dp, arr, 0);
        char[] res = new char[arr.length];
        int ix = 0;
        while (ix < arr.length) {
            for (int i = 0; i < state.len; i++) {
                res[ix++] = state.ch;
            }
            if (ix < arr.length - 1) {
                state = dp[ix];
            }
        }
        return new String(res);
    }

    static State go(State[] dp, char[] arr, int ix) {
        if (ix == arr.length) {
            return new State(); // terminal
        }
        if (ix > arr.length - 3) {
            return null; // invalid
        }
        if (dp[ix] != null) {
            return dp[ix];
        }
        // len=3
        State res = min(arr, ix, 3);
        State tmp = go(dp, arr, ix + 3);
        if (tmp != null) {
            res.count += tmp.count;
        } else {
            res = null;
        }
        // len=4
        if (ix <= arr.length - 4) {
            State m = min(arr, ix, 4);
            tmp = go(dp, arr, ix + 4);
            if (tmp != null) {
                m.count += tmp.count;
                if (less(dp, m, res, ix)) {
                    res = m;
                }
            }
        }
        // len=5
        if (ix <= arr.length - 5) {
            State m = min(arr, ix, 5);
            tmp = go(dp, arr, ix + 5);
            if (tmp != null) {
                m.count += tmp.count;
                if (less(dp, m, res, ix)) {
                    res = m;
                }
            }
        }
        return dp[ix] = res;
    }

    static boolean less(State[] dp, State f, State s, int ix) {
        if (s == null || f.count < s.count) {
            return true;
        }
        if (f.count > s.count) {
            return false;
        }
        int i = 0, j = 0;
        while (f.ch == s.ch) {
            if (f.len - i < s.len - j) {
                ix += f.len - i;
                j = f.len - i;
                i = 0;
                f = dp[ix];
            } else if (f.len - i > s.len - j) {
                ix += s.len - j;
                i = s.len - j;
                j = 0;
                s = dp[ix];
            } else {
                break;
            }
        }
        return f.ch < s.ch;
    }

    static State min(char[] arr, int ix, int len) {
        State res = new State();
        res.count = 1_000_000;
        res.len = len;
        for (char ch = 'a'; ch <= 'z'; ch++) {
            int tmp = 0;
            for (int i = ix; i < ix + len; i++) {
                tmp += Math.abs(arr[i] - ch);
            }
            if (tmp < res.count) {
                res.ch = ch;
                res.count = tmp;
            }
        }
        return res;
    }
}

class State {
    int len = 0;
    char ch = 0;
    int count = 0;
}
