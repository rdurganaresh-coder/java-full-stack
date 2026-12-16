package leetcode.strings.lc_2207_maximize_number_of_subsequences_in_a_string.java;

// Problem: Maximize Number of Subsequences in a String
// Approach 1/1: Easiest Java Solution!!!
// Source: https://leetcode.com/problems/maximize-number-of-subsequences-in-a-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2207 - Maximize Number of Subsequences in a String (Medium)
 *
 * You are given a 0-indexed string text and another 0-indexed string pattern of length 2, both of which
 * consist of only lowercase English letters.
 *
 * You can add either pattern[0] or pattern[1] anywhere in text exactly once. Note that the character can be
 * added even at the beginning or at the end of text.
 *
 * Return the maximum number of times pattern can occur as a subsequence of the modified text.
 *
 * A subsequence is a string that can be derived from another string by deleting some or no characters
 * without changing the order of the remaining characters.
 *
 * Example 1:
 *
 * Input: text = "abdcdbc", pattern = "ac"
 * Output: 4
 * Explanation:
 * If we add pattern[0] = 'a' in between text[1] and text[2], we get "abadcdbc". Now, the number of times
 * "ac" occurs as a subsequence is 4.
 * Some other strings which have 4 subsequences "ac" after adding a character to text are "aabdcdbc" and
 * "abdacdbc".
 * However, strings such as "abdcadbc", "abdccdbc", and "abdcdbcc", although obtainable, have only 3
 * subsequences "ac" and are thus suboptimal.
 * It can be shown that it is not possible to get more than 4 subsequences "ac" by adding only one character.
 *
 * Example 2:
 *
 * Input: text = "aabb", pattern = "ab"
 * Output: 6
 * Explanation:
 * Some of the strings which can be obtained from text and have 6 subsequences "ab" are "aaabb", "aaabb",
 * and "aabbb".
 *
 * Constraints:
 *
 * - 1 <= text.length <= 10^5
 *
 * - pattern.length == 2
 *
 * - text and pattern consist only of lowercase English letters.
 */
public class Solution2207_MaximizeNumberOfSubsequencesInAString {
    public long maximumSubsequenceCount(String text, String pattern) {
        int n = text.length();
        
        int arr[]=new int[n+1];
        int arr2[]=new int[n+1];
        for(int i=1;i<=n;i++)
            {
                arr[i]=arr[i-1];
                char ch = text.charAt(i-1);
                if(ch==pattern.charAt(0))
                {
                    arr[i]++;
                }
            }
        for(int i=n-1;i>=0;i--)
            {
                arr2[i]=arr2[i+1];
                char ch = text.charAt(i);
                if(ch==pattern.charAt(1))
                {
                    arr2[i]++;
                }
            }
        long count=arr2[0];
        for(int i=0;i<n;i++)
            {
                if(text.charAt(i)==pattern.charAt(0))
                {
                    count+=arr2[i+1];
                }
            }
        long count2=arr[n];
        for(int i=0;i<n;i++)
            {
                if(text.charAt(i)==pattern.charAt(1))
                {
                    count2+=arr[i];
                }
            }
        return Math.max(count,count2);
    }
}
