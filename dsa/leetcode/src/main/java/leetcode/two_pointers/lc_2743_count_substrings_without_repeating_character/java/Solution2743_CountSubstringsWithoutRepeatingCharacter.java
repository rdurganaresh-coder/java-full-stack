package leetcode.two_pointers.lc_2743_count_substrings_without_repeating_character.java;

// Problem: Count Substrings Without Repeating Character
// Approach 1/1: Official Editorial #1
// Source: https://leetcode.com/problems/count-substrings-without-repeating-character/

import java.util.*;

public class Solution2743_CountSubstringsWithoutRepeatingCharacter {

    public int numberOfSpecialSubstrings(String s) {
        int substringCount = 0;

        int start = 0;
        int[] freq = new int[26];
        for (int end = 0; end < s.length(); end++) {
            freq[s.charAt(end) - 'a']++;

            while (freq[s.charAt(end) - 'a'] > 1) {
                freq[s.charAt(start) - 'a']--;
                start++;
            }

            substringCount += (end - start + 1);
        }

        return substringCount;
    }
}
