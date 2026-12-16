package leetcode.two_pointers.lc_1358_number_of_substrings_containing_all_three_characters.java;

// Problem: Number of Substrings Containing All Three Characters
// Approach 3/3: ✔️ Sliding Window | Python | C++ | Java | JS | C# | Go | Rust | Swift | Kotlin
// Source: https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1358 - Number of Substrings Containing All Three Characters (Medium)
 *
 * Given a string s consisting only of characters a, b and c.
 *
 * Return the number of substrings containing at least one occurrence of all these characters a, b and c.
 *
 * Example 1:
 *
 * Input: s = "abcabc"
 * Output: 10
 * Explanation: The substrings containing at least one occurrence of the characters a, b and c are "abc",
 * "abca", "abcab", "abcabc", "bca", "bcab", "bcabc", "cab", "cabc" and "abc" (again).
 *
 * Example 2:
 *
 * Input: s = "aaacb"
 * Output: 3
 * Explanation: The substrings containing at least one occurrence of the characters a, b and c are "aaacb",
 * "aacb" and "acb".
 *
 * Example 3:
 *
 * Input: s = "abc"
 * Output: 1
 *
 * Constraints:
 *
 * - 3 <= s.length <= 5 x 10^4
 *
 * - s only consists of 'a', 'b' or 'c' characters.
 */
public class Solution1358_NumberOfSubstringsContainingAllThreeCharacters_Approach3 {
    public int numberOfSubstrings(String s) {
        int count = 0;
        int left = 0;
        int[] charCount = new int[3];

        for (int right = 0; right < s.length(); right++) {
            charCount[s.charAt(right) - 'a']++;

            while (charCount[0] > 0 && charCount[1] > 0 && charCount[2] > 0) {
                count += s.length() - right;
                charCount[s.charAt(left) - 'a']--;
                left++;
            }
        }

        return count;
    }
}
