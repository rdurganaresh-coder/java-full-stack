package leetcode.strings.lc_3234_count_the_number_of_substrings_with_dominant_ones.java;

// Problem: Count the Number of Substrings With Dominant Ones
// Approach 3/3: 💤 You don't understand? You'll understand NOW! 💤
// Source: https://leetcode.com/problems/count-the-number-of-substrings-with-dominant-ones/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3234 - Count the Number of Substrings With Dominant Ones (Medium)
 *
 * You are given a binary string s.
 *
 * Return the number of substrings with dominant ones.
 *
 * A string has dominant ones if the number of ones in the string is greater than or equal to the square of
 * the number of zeros in the string.
 *
 * Example 1:
 *
 * Input: s = "00011"
 *
 * Output: 5
 *
 * Explanation:
 *
 * The substrings with dominant ones are shown in the table below.
 *
 * i |
 * j |
 * s[i..j] |
 * Number of Zeros |
 * Number of Ones |
 *
 * 3 |
 * 3 |
 * 1 |
 * 0 |
 * 1 |
 *
 * 4 |
 * 4 |
 * 1 |
 * 0 |
 * 1 |
 *
 * 2 |
 * 3 |
 * 01 |
 * 1 |
 * 1 |
 *
 * 3 |
 * 4 |
 * 11 |
 * 0 |
 * 2 |
 *
 * 2 |
 * 4 |
 * 011 |
 * 1 |
 * 2 |
 *
 * Example 2:
 *
 * Input: s = "101101"
 *
 * Output: 16
 *
 * Explanation:
 *
 * The substrings with non-dominant ones are shown in the table below.
 *
 * Since there are 21 substrings total and 5 of them have non-dominant ones, it follows that there are 16
 * substrings with dominant ones.
 *
 * i |
 * j |
 * s[i..j] |
 * Number of Zeros |
 * Number of Ones |
 *
 * 1 |
 * 1 |
 * 0 |
 * 1 |
 * 0 |
 *
 * 4 |
 * 4 |
 * 0 |
 * 1 |
 * 0 |
 *
 * 1 |
 * 4 |
 * 0110 |
 * 2 |
 * 2 |
 *
 * 0 |
 * 4 |
 * 10110 |
 * 2 |
 * 3 |
 *
 * 1 |
 * 5 |
 * 01101 |
 * 2 |
 * 3 |
 *
 * Constraints:
 *
 * - 1 <= s.length <= 4 * 10^4
 *
 * - s consists only of characters '0' and '1'.
 */
public class Solution3234_CountTheNumberOfSubstringsWithDominantOnes_Approach3 {
    public int numberOfSubstrings(String s) {
        int n = s.length();
        int[] prev_zero = new int[n + 1];
        prev_zero[0] = -1;
        int res = 0;

        for (int i = 0; i < n; i++) {
            if (i == 0 || s.charAt(i - 1) == '0') {
                prev_zero[i + 1] = i;
            } else {
                prev_zero[i + 1] = prev_zero[i];
            }
        }

        for (int end = 1; end <= n; end++) {
            int zero_count = s.charAt(end - 1) == '0' ? 1 : 0;
            int current_pos = end;

            while (current_pos > 0 && zero_count * zero_count <= n) {
                int segment_length = end - prev_zero[current_pos]; 
                int one_count = segment_length - zero_count;

                if (zero_count * zero_count <= one_count) {
                    int max_valid_length = one_count - zero_count * zero_count + 1;
                    int available_length = current_pos - prev_zero[current_pos];
                    res += Math.min(available_length, max_valid_length);
                }

                current_pos = prev_zero[current_pos];
                zero_count++;
            }
        }

        return res;
    }
}
