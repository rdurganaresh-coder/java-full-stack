package leetcode.strings.lc_1160_find_words_that_can_be_formed_by_characters.java;

// Problem: Find Words That Can Be Formed by Characters
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/find-words-that-can-be-formed-by-characters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1160 - Find Words That Can Be Formed by Characters (Easy)
 *
 * You are given an array of strings words and a string chars.
 *
 * A string is good if it can be formed by characters from chars (each character can only be used once for
 * each word in words).
 *
 * Return the sum of lengths of all good strings in words.
 *
 * Example 1:
 *
 * Input: words = ["cat","bt","hat","tree"], chars = "atach"
 * Output: 6
 * Explanation: The strings that can be formed are "cat" and "hat" so the answer is 3 + 3 = 6.
 *
 * Example 2:
 *
 * Input: words = ["hello","world","leetcode"], chars = "welldonehoneyr"
 * Output: 10
 * Explanation: The strings that can be formed are "hello" and "world" so the answer is 5 + 5 = 10.
 *
 * Constraints:
 *
 * - 1 <= words.length <= 1000
 *
 * - 1 <= words[i].length, chars.length <= 100
 *
 * - words[i] and chars consist of lowercase English letters.
 */
public class Solution1160_FindWordsThatCanBeFormedByCharacters_Approach1 {
    public int countCharacters(String[] words, String chars) {
        Map<Character, Integer> counts = new HashMap();
        for (Character c : chars.toCharArray()) {
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }
        
        int ans = 0;
        for (String word : words) {
            Map<Character, Integer> wordCount = new HashMap();
            for (Character c : word.toCharArray()) {
                wordCount.put(c, wordCount.getOrDefault(c, 0) + 1);
            }
            
            boolean good = true;
            for (Character c : wordCount.keySet()) {
                if (counts.getOrDefault(c, 0) < wordCount.get(c)) {
                    good = false;
                    break;
                }
            }
            
            if (good) {
                ans += word.length();
            }
        }
        
        return ans;
    }
}
