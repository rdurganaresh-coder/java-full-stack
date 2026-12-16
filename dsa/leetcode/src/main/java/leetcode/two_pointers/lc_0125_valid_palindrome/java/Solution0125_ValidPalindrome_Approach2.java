package leetcode.two_pointers.lc_0125_valid_palindrome.java;

// Problem: Valid Palindrome
// Approach 2/3: Clean & Simple ✨ | Efficient ⚡ | Beginner-Friendly 👶 | Easy Explanation 🧠
// Source: https://leetcode.com/problems/valid-palindrome/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #125 - Valid Palindrome (Easy)
 *
 * A phrase is a palindrome if, after converting all uppercase letters into lowercase letters and removing
 * all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include
 * letters and numbers.
 *
 * Given a string s, return true if it is a palindrome, or false otherwise.
 *
 * Example 1:
 *
 * Input: s = "A man, a plan, a canal: Panama"
 * Output: true
 * Explanation: "amanaplanacanalpanama" is a palindrome.
 *
 * Example 2:
 *
 * Input: s = "race a car"
 * Output: false
 * Explanation: "raceacar" is not a palindrome.
 *
 * Example 3:
 *
 * Input: s = " "
 * Output: true
 * Explanation: s is an empty string "" after removing non-alphanumeric characters.
 * Since an empty string reads the same forward and backward, it is a palindrome.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 2 * 10^5
 *
 * - s consists only of printable ASCII characters.
 */
public class Solution0125_ValidPalindrome_Approach2 {
    public boolean isPalindrome(String s) {
        StringBuilder newStr = new StringBuilder();
        for (char i : s.toCharArray()) {
            if (Character.isLetterOrDigit(i)) {
                newStr.append(Character.toLowerCase(i));
            }
        }
        int l = 0, r = newStr.length() - 1;
        while (l < r) {
            if (newStr.charAt(l++) != newStr.charAt(r--)) return false;
        }
        return true;
    }
}
