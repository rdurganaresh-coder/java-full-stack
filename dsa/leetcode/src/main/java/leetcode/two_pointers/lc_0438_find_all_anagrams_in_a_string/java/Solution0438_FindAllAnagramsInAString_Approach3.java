package leetcode.two_pointers.lc_0438_find_all_anagrams_in_a_string.java;

// Problem: Find All Anagrams in a String
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/find-all-anagrams-in-a-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #438 - Find All Anagrams in a String (Medium)
 *
 * Given two strings s and p, return an array of all the start indices of p's anagrams in s. You may return
 * the answer in any order.
 *
 * Example 1:
 *
 * Input: s = "cbaebabacd", p = "abc"
 * Output: [0,6]
 * Explanation:
 * The substring with start index = 0 is "cba", which is an anagram of "abc".
 * The substring with start index = 6 is "bac", which is an anagram of "abc".
 *
 * Example 2:
 *
 * Input: s = "abab", p = "ab"
 * Output: [0,1,2]
 * Explanation:
 * The substring with start index = 0 is "ab", which is an anagram of "ab".
 * The substring with start index = 1 is "ba", which is an anagram of "ab".
 * The substring with start index = 2 is "ab", which is an anagram of "ab".
 *
 * Constraints:
 *
 * - 1 <= s.length, p.length <= 3 * 10^4
 *
 * - s and p consist of lowercase English letters.
 */
public class Solution0438_FindAllAnagramsInAString_Approach3 {
    public List<Integer> findAnagrams(String s, String p) {
        int startIndex = 0;
        Map<Character, Integer> pMap = new HashMap<>(), sMap = new HashMap<>();
        List<Integer> res = new ArrayList<>();
        
        for(char c: p.toCharArray())
            pMap.put(c, 1 + pMap.getOrDefault(c, 0));
        
        for(int i = 0; i < s.length(); i++) {
            sMap.put(s.charAt(i), 1 + sMap.getOrDefault(s.charAt(i), 0));
            
            if(i >= p.length() - 1) {
                if(sMap.equals(pMap))
                    res.add(startIndex);
                
                //if current character is in sMap, remove it and re-update the map.
                if(sMap.containsKey(s.charAt(startIndex))) {
                    sMap.put(s.charAt(startIndex), sMap.get(s.charAt(startIndex)) - 1);
                    if(sMap.get(s.charAt(startIndex)) == 0)
                        sMap.remove(s.charAt(startIndex));
                }
                startIndex += 1;
            }
        }
        
        return res;
    }
}
