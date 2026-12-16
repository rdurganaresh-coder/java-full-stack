package leetcode.strings.lc_0290_word_pattern.java;

// Problem: Word Pattern
// Approach 3/3: NeetCode Optimal Java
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
public class Solution0290_WordPattern_Approach3 {
    public boolean wordPattern(String pattern, String s) {
        String[] sArray = s.split("\s");
        if(sArray.length != pattern.length()) {
            return false;
        }
        
        HashMap<Character,String> charToWord = new HashMap<>();
        HashMap<String,Character> wordToChar = new HashMap<>();
        
        for (int i = 0; i < pattern.length(); i++) {
        
            if(charToWord.containsKey(pattern.charAt(i)) && !charToWord.get(pattern.charAt(i)).equals(sArray[i])) {
                return false;
            }
            
            if(wordToChar.containsKey(sArray[i]) && !wordToChar.get(sArray[i]).equals(pattern.charAt(i))) {
                return false;
            }
            
            charToWord.put(pattern.charAt(i),sArray[i]);
            wordToChar.put(sArray[i],pattern.charAt(i));
        }
        return true;    
    }
}
