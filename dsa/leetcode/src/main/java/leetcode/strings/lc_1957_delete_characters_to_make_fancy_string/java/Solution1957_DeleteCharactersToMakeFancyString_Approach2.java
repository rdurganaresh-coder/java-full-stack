package leetcode.strings.lc_1957_delete_characters_to_make_fancy_string.java;

// Problem: Delete Characters to Make Fancy String
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/delete-characters-to-make-fancy-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1957 - Delete Characters to Make Fancy String (Easy)
 *
 * A fancy string is a string where no three consecutive characters are equal.
 *
 * Given a string s, delete the minimum possible number of characters from s to make it fancy.
 *
 * Return the final string after the deletion. It can be shown that the answer will always be unique.
 *
 * Example 1:
 *
 * Input: s = "leeetcode"
 * Output: "leetcode"
 * Explanation:
 * Remove an 'e' from the first group of 'e's to create "leetcode".
 * No three consecutive characters are equal, so return "leetcode".
 *
 * Example 2:
 *
 * Input: s = "aaabaaaa"
 * Output: "aabaa"
 * Explanation:
 * Remove an 'a' from the first group of 'a's to create "aabaaaa".
 * Remove two 'a's from the second group of 'a's to create "aabaa".
 * No three consecutive characters are equal, so return "aabaa".
 *
 * Example 3:
 *
 * Input: s = "aab"
 * Output: "aab"
 * Explanation: No three consecutive characters are equal, so return "aab".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists only of lowercase English letters.
 */
public class Solution1957_DeleteCharactersToMakeFancyString_Approach2 {

    public String makeFancyString(String s) {
        // If the size of the string is less than 3, return it.
        if (s.length() < 3) {
            return s;
        }

        // Convert to char array for mutability.
        char[] arr = s.toCharArray();
        int j = 2;

        // Iterate from the 3rd character onwards.
        for (int i = 2; i < s.length(); ++i) {
            // If the current character is not equal to the previously inserted
            // two characters, then we can add it to the array.
            if (arr[i] != arr[j - 1] || arr[i] != arr[j - 2]) {
                arr[j++] = arr[i];
            }
        }

        // Return only the valid portion of the array.
        return new String(arr, 0, j);
    }
}
