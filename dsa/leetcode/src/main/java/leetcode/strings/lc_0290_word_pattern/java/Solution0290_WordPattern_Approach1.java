package leetcode.strings.lc_0290_word_pattern.java;

// Problem: Word Pattern
// Approach 1/3: Python 3    ||    2 lines, w/ explanation    ||     T/S:  99%  /  84%
// Source: https://leetcode.com/problems/word-pattern/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #290 - Word Pattern (Easy)
 *
 * Given a pattern and a string s, find if s follows the same pattern.
 *
 * Here follow means a full match, such that there is a bijection between a letter in pattern and a non-
 * empty word in s. Specifically:
 *
 * - Each letter in pattern maps to exactly one unique word in s.
 *
 * - Each unique word in s maps to exactly one letter in pattern.
 *
 * - No two letters map to the same word, and no two words map to the same letter.
 *
 * Example 1:
 *
 * Input: pattern = "abba", s = "dog cat cat dog"
 *
 * Output: true
 *
 * Explanation:
 *
 * The bijection can be established as:
 *
 * - 'a' maps to "dog".
 *
 * - 'b' maps to "cat".
 *
 * Example 2:
 *
 * Input: pattern = "abba", s = "dog cat cat fish"
 *
 * Output: false
 *
 * Example 3:
 *
 * Input: pattern = "aaaa", s = "dog cat cat dog"
 *
 * Output: false
 *
 * Constraints:
 *
 * - 1 <= pattern.length <= 300
 *
 * - pattern contains only lower-case English letters.
 *
 * - 1 <= s.length <= 3000
 *
 * - s contains only lowercase English letters and spaces ' '.
 *
 * - s does not contain any leading or trailing spaces.
 *
 * - All the words in s are separated by a single space.
 */
public class Solution0290_WordPattern_Approach1 {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        
        if (pattern.length() != words.length) {
            return false;}

        HashMap<Character, String> charToWord = new HashMap<>();
        HashSet<String> seenWords = new HashSet<>();

        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String w = words[i];

            if (charToWord.containsKey(c)) {
                if (!charToWord.get(c).equals(w)) {
                    return false;}
            } else {
                if (seenWords.contains(w)) {
                    return false;}
                charToWord.put(c, w);
                seenWords.add(w);}}
        return true;
    }
}
