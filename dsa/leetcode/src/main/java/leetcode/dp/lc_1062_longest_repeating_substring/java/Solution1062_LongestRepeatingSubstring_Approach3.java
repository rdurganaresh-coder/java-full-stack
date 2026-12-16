package leetcode.dp.lc_1062_longest_repeating_substring.java;

// Problem: Longest Repeating Substring
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/longest-repeating-substring/

import java.util.*;

public class Solution1062_LongestRepeatingSubstring_Approach3 {

    public int longestRepeatingSubstring(String s) {
        int length = s.length();
        String[] suffixes = new String[length];

        // Create suffix array
        for (int i = 0; i < length; i++) {
            suffixes[i] = s.substring(i);
        }
        // Sort the suffixes
        Arrays.sort(suffixes);

        int maxLength = 0;
        // Find the longest common prefix between consecutive sorted suffixes
        for (int i = 1; i < length; i++) {
            int j = 0;
            while (
                j < Math.min(suffixes[i].length(), suffixes[i - 1].length()) &&
                suffixes[i].charAt(j) == suffixes[i - 1].charAt(j)
            ) {
                j++;
            }
            maxLength = Math.max(maxLength, j);
        }
        return maxLength;
    }
}
