package leetcode.strings.lc_2273_find_resultant_array_after_removing_anagrams.java;

// Problem: Find Resultant Array After Removing Anagrams
// Approach 2/3: ✅ Easy Description + Hashmap/Sorting Approach [C++/Python/Java]
// Source: https://leetcode.com/problems/find-resultant-array-after-removing-anagrams/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2273 - Find Resultant Array After Removing Anagrams (Easy)
 *
 * You are given a 0-indexed string array words, where words[i] consists of lowercase English letters.
 *
 * In one operation, select any index i such that 0 < i < words.length and words[i - 1] and words[i] are
 * anagrams, and delete words[i] from words. Keep performing this operation as long as you can select an
 * index that satisfies the conditions.
 *
 * Return words after performing all operations. It can be shown that selecting the indices for each
 * operation in any arbitrary order will lead to the same result.
 *
 * An Anagram is a word or phrase formed by rearranging the letters of a different word or phrase using all
 * the original letters exactly once. For example, "dacb" is an anagram of "abdc".
 *
 * Example 1:
 *
 * Input: words = ["abba","baba","bbaa","cd","cd"]
 * Output: ["abba","cd"]
 * Explanation:
 * One of the ways we can obtain the resultant array is by using the following operations:
 * - Since words[2] = "bbaa" and words[1] = "baba" are anagrams, we choose index 2 and delete words[2].
 *   Now words = ["abba","baba","cd","cd"].
 * - Since words[1] = "baba" and words[0] = "abba" are anagrams, we choose index 1 and delete words[1].
 *   Now words = ["abba","cd","cd"].
 * - Since words[2] = "cd" and words[1] = "cd" are anagrams, we choose index 2 and delete words[2].
 *   Now words = ["abba","cd"].
 * We can no longer perform any operations, so ["abba","cd"] is the final answer.
 *
 * Example 2:
 *
 * Input: words = ["a","b","c","d","e"]
 * Output: ["a","b","c","d","e"]
 * Explanation:
 * No two adjacent strings in words are anagrams of each other, so no operations are performed.
 *
 * Constraints:
 *
 * - 1 <= words.length <= 100
 *
 * - 1 <= words[i].length <= 10
 *
 * - words[i] consists of lowercase English letters.
 */
public class Solution2273_FindResultantArrayAfterRemovingAnagrams_Approach2 {
    public List<String> removeAnagrams(String[] words) {
        int n = words.length;
        List<Map<Character, Integer>> freq = new ArrayList<>();
        for (String w : words) {
            Map<Character, Integer> map = new HashMap<>();
            for (char c : w.toCharArray())
                map.put(c, map.getOrDefault(c, 0) + 1);
            freq.add(map);
        }

        List<String> ans = new ArrayList<>();
        ans.add(words[0]);
        for (int i = 1; i < n; i++) {
            if (!freq.get(i).equals(freq.get(i - 1)))
                ans.add(words[i]);
        }
        return ans;
    }
}
