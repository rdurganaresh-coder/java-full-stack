package leetcode.strings.lc_0049_group_anagrams.java;

// Problem: Group Anagrams
// Approach 1/2: 【Video】Create keys for group of strings - 2 solutions
// Source: https://leetcode.com/problems/group-anagrams/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #49 - Group Anagrams (Medium)
 *
 * Given an array of strings strs, group the anagrams together. You can return the answer in any order.
 *
 * Example 1:
 *
 * Input: strs = ["eat","tea","tan","ate","nat","bat"]
 *
 * Output: [["bat"],["nat","tan"],["ate","eat","tea"]]
 *
 * Explanation:
 *
 * - There is no string in strs that can be rearranged to form "bat".
 *
 * - The strings "nat" and "tan" are anagrams as they can be rearranged to form each other.
 *
 * - The strings "ate", "eat", and "tea" are anagrams as they can be rearranged to form each other.
 *
 * Example 2:
 *
 * Input: strs = [""]
 *
 * Output: [[""]]
 *
 * Example 3:
 *
 * Input: strs = ["a"]
 *
 * Output: [["a"]]
 *
 * Constraints:
 *
 * - 1 <= strs.length <= 10^4
 *
 * - 0 <= strs[i].length <= 100
 *
 * - strs[i] consists of lowercase English letters.
 */
public class Solution0049_GroupAnagrams_Approach1 {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> ans = new HashMap<>();

        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            if (!ans.containsKey(key)) {
                ans.put(key, new ArrayList<>());
            }
            ans.get(key).add(s);
        }

        return new ArrayList<>(ans.values());        
    }
}
