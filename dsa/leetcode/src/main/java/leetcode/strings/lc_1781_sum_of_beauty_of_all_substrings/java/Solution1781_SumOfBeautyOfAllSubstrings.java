package leetcode.strings.lc_1781_sum_of_beauty_of_all_substrings.java;

// Problem: Sum of Beauty of All Substrings
// Approach 1/1: Simple O(N^2) Solution with O(1) Space
// Source: https://leetcode.com/problems/sum-of-beauty-of-all-substrings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1781 - Sum of Beauty of All Substrings (Medium)
 *
 * The beauty of a string is the difference in frequencies between the most frequent and least frequent
 * characters.
 *
 * - For example, the beauty of "abaacc" is 3 - 1 = 2.
 *
 * Given a string s, return the sum of beauty of all of its substrings.
 *
 * Example 1:
 *
 * Input: s = "aabcb"
 * Output: 5
 * Explanation: The substrings with non-zero beauty are ["aab","aabc","aabcb","abcb","bcb"], each with
 * beauty equal to 1.
 *
 * Example 2:
 *
 * Input: s = "aabcbaa"
 * Output: 17
 *
 * Constraints:
 *
 * - 1 <= s.length <=^ 500
 *
 * - s consists of only lowercase English letters.
 */
public class Solution1781_SumOfBeautyOfAllSubstrings {
    public int beautySum(String s) {
        int totalBeauty = 0;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            // Frequency array for the substring s[i...j]
            int[] freq = new int[26];
            
            for (int j = i; j < n; j++) {
                // Update frequency for the new character
                freq[s.charAt(j) - 'a']++;
                int minFreq = Integer.MAX_VALUE;
                int maxFreq = Integer.MIN_VALUE;
                // Find min and max in the current frequency array
                for (int k = 0; k < 26; k++) {
                    if (freq[k] > 0) { // Only consider present characters
                        minFreq = Math.min(minFreq, freq[k]);
                        maxFreq = Math.max(maxFreq, freq[k]);
                    }
                }
                
                // Add the beauty of the current substring s[i...j]
                totalBeauty += (maxFreq - minFreq);
            }
        }
        
        return totalBeauty;
    }
}
