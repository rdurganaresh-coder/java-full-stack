package leetcode.strings.lc_0205_isomorphic_strings.java;

// Problem: Isomorphic Strings
// Approach 1/2: 【Video】Keep pairs in HashMap - 2 solutions + Bonus idea.
// Source: https://leetcode.com/problems/isomorphic-strings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #205 - Isomorphic Strings (Easy)
 *
 * Given two strings s and t, determine if they are isomorphic.
 *
 * Two strings s and t are isomorphic if the characters in s can be replaced to get t.
 *
 * All occurrences of a character must be replaced with another character while preserving the order of
 * characters. No two characters may map to the same character, but a character may map to itself.
 *
 * Example 1:
 *
 * Input: s = "egg", t = "add"
 *
 * Output: true
 *
 * Explanation:
 *
 * The strings s and t can be made identical by:
 *
 * - Mapping 'e' to 'a'.
 *
 * - Mapping 'g' to 'd'.
 *
 * Example 2:
 *
 * Input: s = "f11", t = "b23"
 *
 * Output: false
 *
 * Explanation:
 *
 * The strings s and t can not be made identical as '1' needs to be mapped to both '2' and '3'.
 *
 * Example 3:
 *
 * Input: s = "paper", t = "title"
 *
 * Output: true
 *
 * Constraints:
 *
 * - 1 <= s.length <= 5 * 10^4
 *
 * - t.length == s.length
 *
 * - s and t consist of any valid ascii character.
 */
public class Solution0205_IsomorphicStrings_Approach1 {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character, Integer> charIndexS = new HashMap<>();
        HashMap<Character, Integer> charIndexT = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            if (!charIndexS.containsKey(s.charAt(i))) {
                charIndexS.put(s.charAt(i), i);
            }

            if (!charIndexT.containsKey(t.charAt(i))) {
                charIndexT.put(t.charAt(i), i);
            }

            if (!charIndexS.get(s.charAt(i)).equals(charIndexT.get(t.charAt(i)))) {
                return false;
            }
        }

        return true;        
    }
}
