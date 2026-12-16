package leetcode.strings.lc_1417_reformat_the_string.java;

// Problem: Reformat The String
// Approach 1/1: Easy | Beats 99% | Java
// Source: https://leetcode.com/problems/reformat-the-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1417 - Reformat The String (Easy)
 *
 * You are given an alphanumeric string s. (Alphanumeric string is a string consisting of lowercase English
 * letters and digits).
 *
 * You have to find a permutation of the string where no letter is followed by another letter and no digit
 * is followed by another digit. That is, no two adjacent characters have the same type.
 *
 * Return the reformatted string or return an empty string if it is impossible to reformat the string.
 *
 * Example 1:
 *
 * Input: s = "a0b1c2"
 * Output: "0a1b2c"
 * Explanation: No two adjacent characters have the same type in "0a1b2c". "a0b1c2", "0a1b2c", "0c2a1b" are
 * also valid permutations.
 *
 * Example 2:
 *
 * Input: s = "leetcode"
 * Output: ""
 * Explanation: "leetcode" has only characters so we cannot separate them by digits.
 *
 * Example 3:
 *
 * Input: s = "1229857369"
 * Output: ""
 * Explanation: "1229857369" has only digits so we cannot separate them by characters.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 500
 *
 * - s consists of only lowercase English letters and/or digits.
 */
public class Solution1417_ReformatTheString {
    public String reformat(String s) {

        int len = s.length();
        char[] sArr = s.toCharArray();
        char[] letters = new char[len];
        char[] numbers = new char [len];
        int lCounter = 0;
        int nCounter = 0;

        for (char  ch : sArr) {
            if (Character.isDigit(ch)) {
                numbers[nCounter++] = ch;
            } else {
                letters[lCounter++] = ch;
            }
        }

        if (Math.abs(lCounter - nCounter) > 1) {
            return "";
        }
        
        boolean letterTurn = lCounter >= nCounter;
        
        for (int i = 0; i < len; i++) {
            if (letterTurn) {
                sArr[i] = letters[--lCounter];
            } else {
                sArr[i] = numbers[--nCounter];
            }
            letterTurn = !letterTurn;
        }

        return new String(sArr);
    }
}
