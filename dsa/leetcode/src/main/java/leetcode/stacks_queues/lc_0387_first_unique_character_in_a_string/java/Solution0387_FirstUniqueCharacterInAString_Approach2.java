package leetcode.stacks_queues.lc_0387_first_unique_character_in_a_string.java;

// Problem: First Unique Character in a String
// Approach 2/3: 【Video】2 simple solutions - can be used for other problem!
// Source: https://leetcode.com/problems/first-unique-character-in-a-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #387 - First Unique Character in a String (Easy)
 *
 * Given a string s, find the first non-repeating character in it and return its index. If it does not
 * exist, return -1.
 *
 * Example 1:
 *
 * Input: s = "leetcode"
 *
 * Output: 0
 *
 * Explanation:
 *
 * The character 'l' at index 0 is the first character that does not occur at any other index.
 *
 * Example 2:
 *
 * Input: s = "loveleetcode"
 *
 * Output: 2
 *
 * Example 3:
 *
 * Input: s = "aabb"
 *
 * Output: -1
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of only lowercase English letters.
 */
public class Solution0387_FirstUniqueCharacterInAString_Approach2 {
    public int firstUniqChar(String s) {
        Map<Character, Integer> freq = new HashMap<>();

        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < s.length(); i++) {
            if (freq.get(s.charAt(i)) == 1) {
                return i;
            }
        }

        return -1;        
    }
}
