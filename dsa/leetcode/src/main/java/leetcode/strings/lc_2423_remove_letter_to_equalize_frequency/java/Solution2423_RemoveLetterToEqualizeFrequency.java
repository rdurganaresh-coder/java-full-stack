package leetcode.strings.lc_2423_remove_letter_to_equalize_frequency.java;

// Problem: Remove Letter To Equalize Frequency
// Approach 1/1: Simple & readable solution in Java!! ✅✅ with Dry run 😍
// Source: https://leetcode.com/problems/remove-letter-to-equalize-frequency/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2423 - Remove Letter To Equalize Frequency (Easy)
 *
 * You are given a 0-indexed string word, consisting of lowercase English letters. You need to select one
 * index and remove the letter at that index from word so that the frequency of every letter present in word
 * is equal.
 *
 * Return true if it is possible to remove one letter so that the frequency of all letters in word are
 * equal, and false otherwise.
 *
 * Note:
 *
 * - The frequency of a letter x is the number of times it occurs in the string.
 *
 * - You must remove exactly one letter and cannot choose to do nothing.
 *
 * Example 1:
 *
 * Input: word = "abcc"
 * Output: true
 * Explanation: Select index 3 and delete it: word becomes "abc" and each character has a frequency of 1.
 *
 * Example 2:
 *
 * Input: word = "aazz"
 * Output: false
 * Explanation: We must delete a character, so either the frequency of "a" is 1 and the frequency of "z" is
 * 2, or vice versa. It is impossible to make all present letters have equal frequency.
 *
 * Constraints:
 *
 * - 2 <= word.length <= 100
 *
 * - word consists of lowercase English letters only.
 */
public class Solution2423_RemoveLetterToEqualizeFrequency {
    public boolean equalFrequency(String word) {
        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : word.toCharArray())
        {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(char ch : word.toCharArray())
        {
            map.put(ch, map.get(ch) - 1);
            if(map.get(ch) == 0)
            {
                map.remove(ch);
            }

            ArrayList<Integer> list = new ArrayList<>(map.values());
            if(isAllEqual(list))
            {
                return true;
            }

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        return false;
    }

    private boolean isAllEqual(ArrayList<Integer> list)
    {
        for(int i = 1; i < list.size(); i++)
        {
            if(list.get(i - 1) != 0 && list.get(i) != 0)
            {
                if(list.get(i - 1) != list.get(i))
                {
                    return false;
                }
            }
        }

        return true;
    }
}
