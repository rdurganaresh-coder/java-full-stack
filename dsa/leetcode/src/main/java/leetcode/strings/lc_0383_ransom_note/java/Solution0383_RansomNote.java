package leetcode.strings.lc_0383_ransom_note.java;

// Problem: Ransom Note
// Approach 1/1: 【Video】Counting each character - 2 solutions
// Source: https://leetcode.com/problems/ransom-note/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #383 - Ransom Note (Easy)
 *
 * Given two strings ransomNote and magazine, return true if ransomNote can be constructed by using the
 * letters from magazine and false otherwise.
 *
 * Each letter in magazine can only be used once in ransomNote.
 *
 * Example 1:
 *
 * Input: ransomNote = "a", magazine = "b"
 * Output: false
 *
 * Example 2:
 *
 * Input: ransomNote = "aa", magazine = "ab"
 * Output: false
 *
 * Example 3:
 *
 * Input: ransomNote = "aa", magazine = "aab"
 * Output: true
 *
 * Constraints:
 *
 * - 1 <= ransomNote.length, magazine.length <= 10^5
 *
 * - ransomNote and magazine consist of lowercase English letters.
 */
public class Solution0383_RansomNote {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character, Integer> magaHash = new HashMap<>();

        for (char c : magazine.toCharArray()) {
            magaHash.put(c, magaHash.getOrDefault(c, 0) + 1);
        }

        for (char c : ransomNote.toCharArray()) {
            if (!magaHash.containsKey(c) || magaHash.get(c) <= 0) {
                return false;
            }
            magaHash.put(c, magaHash.get(c) - 1);
        }

        return true;
    }
}
