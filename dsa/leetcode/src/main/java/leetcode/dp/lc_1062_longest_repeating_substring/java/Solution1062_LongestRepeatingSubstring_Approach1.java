package leetcode.dp.lc_1062_longest_repeating_substring.java;

// Problem: Longest Repeating Substring
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/longest-repeating-substring/

import java.util.*;

public class Solution1062_LongestRepeatingSubstring_Approach1 {

    public int longestRepeatingSubstring(String s) {
        Set<String> seenSubstrings = new HashSet<>();
        int maxLength = s.length() - 1;

        for (int start = 0; start <= s.length(); start++) {
            int end = start;
            // If the remaining substring is shorter than maxLength,
            // reset the loop
            if (end + maxLength > s.length()) {
                if (--maxLength == 0) break;
                start = -1;
                seenSubstrings.clear();
                continue;
            }
            // Extract substring of length maxLength
            String currentSubstring = s.substring(end, end + maxLength);
            // If the substring is already in the set,
            // it means we've found a repeating substring
            if (!seenSubstrings.add(currentSubstring)) {
                return maxLength;
            }
        }
        return maxLength;
    }
}
