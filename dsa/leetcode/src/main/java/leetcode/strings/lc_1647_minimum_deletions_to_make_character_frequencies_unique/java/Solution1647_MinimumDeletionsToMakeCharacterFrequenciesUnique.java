package leetcode.strings.lc_1647_minimum_deletions_to_make_character_frequencies_unique.java;

// Problem: Minimum Deletions to Make Character Frequencies Unique
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/minimum-deletions-to-make-character-frequencies-unique/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1647 - Minimum Deletions to Make Character Frequencies Unique (Medium)
 *
 * A string s is called good if there are no two different characters in s that have the same frequency.
 *
 * Given a string s, return the minimum number of characters you need to delete to make s good.
 *
 * The frequency of a character in a string is the number of times it appears in the string. For example, in
 * the string "aab", the frequency of 'a' is 2, while the frequency of 'b' is 1.
 *
 * Example 1:
 *
 * Input: s = "aab"
 * Output: 0
 * Explanation: s is already good.
 *
 * Example 2:
 *
 * Input: s = "aaabbbcc"
 * Output: 2
 * Explanation: You can delete two 'b's resulting in the good string "aaabcc".
 * Another way it to delete one 'b' and one 'c' resulting in the good string "aaabbc".
 *
 * Example 3:
 *
 * Input: s = "ceabaacb"
 * Output: 2
 * Explanation: You can delete both 'c's resulting in the good string "eabaab".
 * Note that we only care about characters that are still in the string at the end (i.e. frequency of 0 is
 * ignored).
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s contains only lowercase English letters.
 */
public class Solution1647_MinimumDeletionsToMakeCharacterFrequenciesUnique {
    public int minDeletions(String s) {
        // This Map stores the frequency of characters in String s.
        HashMap<Character, Integer> map = new HashMap<>();
        for(char c: s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        // This set stores the frequency of Characters that we encounter 
        HashSet<Integer> set = new HashSet<>();
        int res = 0;
        for (char c: map.keySet()){
            while (map.get(c) > 0 && set.contains(map.get(c))){
                map.put(c, map.get(c)-1);
                res++;
            }
            set.add(map.get(c));
        }
        return res;
    }
}
