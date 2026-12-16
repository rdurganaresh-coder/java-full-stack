package leetcode.strings.lc_0205_isomorphic_strings.java;

// Problem: Isomorphic Strings
// Approach 2/2: NeetCode Optimal Java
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
public class Solution0205_IsomorphicStrings_Approach2 {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character, Character> mapS = new HashMap<>();
        HashMap<Character, Character> mapT = new HashMap<>();

        int s1=0, t1=0;

        while(s1 < s.length() && t1 < t.length()){
            if((mapS.containsKey(s.charAt(s1)) && mapS.get(s.charAt(s1)) != t.charAt(t1)) ||
            (mapT.containsKey(t.charAt(t1)) && mapT.get(t.charAt(t1)) != s.charAt(s1))){
                return false;
            }
            mapS.put(s.charAt(s1), t.charAt(t1));
            mapT.put(t.charAt(t1), s.charAt(s1));
            s1 += 1;
            t1 += 1;
        }
        return true;
    }
}
