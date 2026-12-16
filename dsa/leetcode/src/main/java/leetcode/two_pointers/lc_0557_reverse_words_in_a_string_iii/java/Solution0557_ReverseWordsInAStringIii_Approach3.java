package leetcode.two_pointers.lc_0557_reverse_words_in_a_string_iii.java;

// Problem: Reverse Words in a String III
// Approach 3/3: 【Video】How we think about a solution - Python, JavaScript, Java, C++
// Source: https://leetcode.com/problems/reverse-words-in-a-string-iii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #557 - Reverse Words in a String III (Easy)
 *
 * Given a string s, reverse the order of characters in each word within a sentence while still preserving
 * whitespace and initial word order.
 *
 * Example 1:
 *
 * Input: s = "Let's take LeetCode contest"
 * Output: "s'teL ekat edoCteeL tsetnoc"
 *
 * Example 2:
 *
 * Input: s = "Mr Ding"
 * Output: "rM gniD"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 5 * 10^4
 *
 * - s contains printable ASCII characters.
 *
 * - s does not contain any leading or trailing spaces.
 *
 * - There is at least one word in s.
 *
 * - All the words in s are separated by a single space.
 */
public class Solution0557_ReverseWordsInAStringIii_Approach3 {
    public String reverseWords(String s) {
        // Split the input string into words and reverse each word
        String[] words = s.split(" ");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            StringBuilder reversedWord = new StringBuilder(word).reverse();
            result.append(reversedWord).append(" ");
        }
        result.deleteCharAt(result.length() - 1);  // Remove the extra space at the end
        
        // Convert StringBuilder to String
        return result.toString();        
    }
}
