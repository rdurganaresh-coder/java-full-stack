package leetcode.dp.lc_0691_stickers_to_spell_word.java;

// Problem: Stickers to Spell Word
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/stickers-to-spell-word/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #691 - Stickers to Spell Word (Hard)
 *
 * We are given n different types of stickers. Each sticker has a lowercase English word on it.
 *
 * You would like to spell out the given string target by cutting individual letters from your collection of
 * stickers and rearranging them. You can use each sticker more than once if you want, and you have infinite
 * quantities of each sticker.
 *
 * Return the minimum number of stickers that you need to spell out target. If the task is impossible, return -1.
 *
 * Note: In all test cases, all words were chosen randomly from the 1000 most common US English words, and
 * target was chosen as a concatenation of two random words.
 *
 * Example 1:
 *
 * Input: stickers = ["with","example","science"], target = "thehat"
 * Output: 3
 * Explanation:
 * We can use 2 "with" stickers, and 1 "example" sticker.
 * After cutting and rearrange the letters of those stickers, we can form the target "thehat".
 * Also, this is the minimum number of stickers necessary to form the target string.
 *
 * Example 2:
 *
 * Input: stickers = ["notice","possible"], target = "basicbasic"
 * Output: -1
 * Explanation:
 * We cannot form the target "basicbasic" from cutting letters from the given stickers.
 *
 * Constraints:
 *
 * - n == stickers.length
 *
 * - 1 <= n <= 50
 *
 * - 1 <= stickers[i].length <= 10
 *
 * - 1 <= target.length <= 15
 *
 * - stickers[i] and target consist of lowercase English letters.
 */
public class Solution0691_StickersToSpellWord_Approach2 {
    public int minStickers(String[] stickers, String target) {
        int N = target.length();
        int[] dp = new int[1 << N];
        for (int i = 1; i < 1 << N; i++) dp[i] = -1;

        for (int state = 0; state < 1 << N; state++) {
            if (dp[state] == -1) continue;
            for (String sticker: stickers) {
                int now = state;
                for (char letter: sticker.toCharArray()) {
                    for (int i = 0; i < N; i++) {
                        if (((now >> i) & 1) == 1) continue;
                        if (target.charAt(i) == letter) {
                            now |= 1 << i;
                            break;
                        }
                    }
                }
                if (dp[now] == -1 || dp[now] > dp[state] + 1) {
                    dp[now] = dp[state] + 1;
                }
            }
        }
        return dp[(1 << N) - 1];
    }
}
