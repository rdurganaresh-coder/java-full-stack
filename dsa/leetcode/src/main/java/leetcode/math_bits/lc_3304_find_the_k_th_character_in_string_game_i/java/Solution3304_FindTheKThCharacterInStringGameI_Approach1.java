package leetcode.math_bits.lc_3304_find_the_k_th_character_in_string_game_i.java;

// Problem: Find the K-th Character in String Game I
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3304 - Find the K-th Character in String Game I (Easy)
 *
 * Alice and Bob are playing a game. Initially, Alice has a string word = "a".
 *
 * You are given a positive integer k.
 *
 * Now Bob will ask Alice to perform the following operation forever:
 *
 * - Generate a new string by changing each character in word to its next character in the English alphabet,
 * and append it to the original word.
 *
 * For example, performing the operation on "c" generates "cd" and performing the operation on "zb"
 * generates "zbac".
 *
 * Return the value of the k^th character in word, after enough operations have been done for word to have
 * at least k characters.
 *
 * Example 1:
 *
 * Input: k = 5
 *
 * Output: "b"
 *
 * Explanation:
 *
 * Initially, word = "a". We need to do the operation three times:
 *
 * - Generated string is "b", word becomes "ab".
 *
 * - Generated string is "bc", word becomes "abbc".
 *
 * - Generated string is "bccd", word becomes "abbcbccd".
 *
 * Example 2:
 *
 * Input: k = 10
 *
 * Output: "c"
 *
 * Constraints:
 *
 * - 1 <= k <= 500
 */
public class Solution3304_FindTheKThCharacterInStringGameI_Approach1 {

    public char kthCharacter(int k) {
        int ans = 0;
        int t;
        while (k != 1) {
            t = 31 - Integer.numberOfLeadingZeros(k);
            if ((1 << t) == k) {
                t--;
            }
            k = k - (1 << t);
            ans++;
        }
        return (char) ('a' + ans);
    }
}
