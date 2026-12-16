package leetcode.math_bits.lc_2083_substrings_that_begin_and_end_with_the_same_letter.java;

// Problem: Substrings That Begin and End With the Same Letter
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/substrings-that-begin-and-end-with-the-same-letter/

import java.util.*;

public class Solution2083_SubstringsThatBeginAndEndWithTheSameLetter_Approach2 {

    public long numberOfSubstrings(String s) {
        long answer = 0;
        long[] frequencyCount = new long[26];

        // Count the frequency of each character in the string.
        for (char ch : s.toCharArray()) {
            frequencyCount[ch - 'a']++;
        }

        // Calculate the total number of valid substrings.
        for (long currentCount : frequencyCount) {
            // Using (currentCount + 1) choose 2 to calculate valid substrings
            // for the current letter.
            answer += ((currentCount + 1) * currentCount) / 2;
        }

        return answer;
    }
}
