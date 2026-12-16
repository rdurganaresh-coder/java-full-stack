package leetcode.strings.lc_0791_custom_sort_string.java;

// Problem: Custom Sort String
// Approach 3/3: Simple and easy to understand java solution using HashMap
// Source: https://leetcode.com/problems/custom-sort-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #791 - Custom Sort String (Medium)
 *
 * You are given two strings order and s. All the characters of order are unique and were sorted in some
 * custom order previously.
 *
 * Permute the characters of s so that they match the order that order was sorted. More specifically, if a
 * character x occurs before a character y in order, then x should occur before y in the permuted string.
 *
 * Return any permutation of s that satisfies this property.
 *
 * Example 1:
 *
 * Input:   order = "cba", s = "abcd"
 *
 * Output:   "cbad"
 *
 * Explanation:  "a", "b", "c" appear in order, so the order of "a", "b", "c" should be "c", "b", and "a".
 *
 * Since "d" does not appear in order, it can be at any position in the returned string. "dcba", "cdba",
 * "cbda" are also valid outputs.
 *
 * Example 2:
 *
 * Input:   order = "bcafg", s = "abcd"
 *
 * Output:   "bcad"
 *
 * Explanation:  The characters "b", "c", and "a" from order dictate the order for the characters in s. The
 * character "d" in s does not appear in order, so its position is flexible.
 *
 * Following the order of appearance in order, "b", "c", and "a" from s should be arranged as "b", "c", "a".
 * "d" can be placed at any position since it's not in order. The output "bcad" correctly follows this rule.
 * Other arrangements like "dbca" or "bcda" would also be valid, as long as "b", "c", "a" maintain their
 * order.
 *
 * Constraints:
 *
 * - 1 <= order.length <= 26
 *
 * - 1 <= s.length <= 200
 *
 * - order and s consist of lowercase English letters.
 *
 * - All the characters of order are unique.
 */
public class Solution0791_CustomSortString_Approach3 {
    public String customSortString(String order, String s) {
        // Step 1: Count frequency of each character in string s
        Map<Character, Integer> map = new HashMap<>() ;
        
        for(char c: s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        
        StringBuilder sb = new StringBuilder();

        // Step 2: Append characters in the order specified by 'order'
        for (char o : order.toCharArray()) {
            if (map.containsKey(o)) {
                int count = map.get(o);
                while (count > 0) {
                    sb.append(o);
                    count--;
                }
                // Mark character as processed
                map.put(o, 0); 
            }
        }
        
        // Step 3: Append any remaining characters that were not in 'order'
        for (char c : s.toCharArray()) {
            if (map.get(c) > 0) {
                sb.append(c);
            }
        }
        
        return sb.toString();
    }
}
