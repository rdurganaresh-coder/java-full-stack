package leetcode.two_pointers.lc_0917_reverse_only_letters.java;

// Problem: Reverse Only Letters
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/reverse-only-letters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #917 - Reverse Only Letters (Easy)
 *
 * Given a string s, reverse the string according to the following rules:
 *
 * - All the characters that are not English letters remain in the same position.
 *
 * - All the English letters (lowercase or uppercase) should be reversed.
 *
 * Return s after reversing it.
 *
 * Example 1:
 *
 * Input: s = "ab-cd"
 * Output: "dc-ba"
 *
 * Example 2:
 *
 * Input: s = "a-bC-dEf-ghIj"
 * Output: "j-Ih-gfE-dCba"
 *
 * Example 3:
 *
 * Input: s = "Test1ng-Leet=code-Q!"
 * Output: "Qedo1ct-eeLg=ntse-T!"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 100
 *
 * - s consists of characters with ASCII values in the range [33, 122].
 *
 * - s does not contain '\"' or '\\'.
 */
public class Solution0917_ReverseOnlyLetters_Approach1 {
    public String reverseOnlyLetters(String S) {
        Stack<Character> letters = new Stack();
        for (char c: S.toCharArray())
            if (Character.isLetter(c))
                letters.push(c);

        StringBuilder ans = new StringBuilder();
        for (char c: S.toCharArray()) {
            if (Character.isLetter(c))
                ans.append(letters.pop());
            else
                ans.append(c);
        }

        return ans.toString();
    }
}
