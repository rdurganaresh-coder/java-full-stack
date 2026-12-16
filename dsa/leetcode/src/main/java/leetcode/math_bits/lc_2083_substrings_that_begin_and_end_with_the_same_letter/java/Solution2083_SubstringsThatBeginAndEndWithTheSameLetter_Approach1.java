package leetcode.math_bits.lc_2083_substrings_that_begin_and_end_with_the_same_letter.java;

// Problem: Substrings That Begin and End With the Same Letter
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/substrings-that-begin-and-end-with-the-same-letter/

import java.util.*;

public class Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach1 {

    public long numberOfSubstrings(String s) {
        int n = s.length();
        // Number of substrings can exceed the integer range
        long answer = 0;
        long[] prefixCount = new long[26];

        for (int i = 0; i < s.length(); i++) {
            // Increment the number of times we encountered the current letter
            // so far.
            prefixCount[s.charAt(i) - 'a']++;

            // Current letter can be paired with all the occurrences of it that
            // comes before, including itself, to form a valid substring.
            answer += prefixCount[s.charAt(i) - 'a'];
        }

        return answer;
    }
}
