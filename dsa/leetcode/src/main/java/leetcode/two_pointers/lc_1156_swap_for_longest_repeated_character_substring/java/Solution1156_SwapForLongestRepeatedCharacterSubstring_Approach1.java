package leetcode.two_pointers.lc_1156_swap_for_longest_repeated_character_substring.java;

// Problem: Swap For Longest Repeated Character Substring
// Approach 1/3: Java|| Optimised
// Source: https://leetcode.com/problems/swap-for-longest-repeated-character-substring/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1156 - Swap For Longest Repeated Character Substring (Medium)
 *
 * You are given a string text. You can swap two of the characters in the text.
 *
 * Return the length of the longest substring with repeated characters.
 *
 * Example 1:
 *
 * Input: text = "ababa"
 * Output: 3
 * Explanation: We can swap the first 'b' with the last 'a', or the last 'b' with the first 'a'. Then, the
 * longest repeated character substring is "aaa" with length 3.
 *
 * Example 2:
 *
 * Input: text = "aaabaaa"
 * Output: 6
 * Explanation: Swap 'b' with the last 'a' (or the first 'a'), and we get longest repeated character
 * substring "aaaaaa" with length 6.
 *
 * Example 3:
 *
 * Input: text = "aaaaa"
 * Output: 5
 * Explanation: No need to swap, longest repeated character substring is "aaaaa" with length is 5.
 *
 * Constraints:
 *
 * - 1 <= text.length <= 2 * 10^4
 *
 * - text consist of lowercase English characters only.
 */
public class Solution1156_SwapForLongestRepeatedCharacterSubstring_Approach1 {
    public int maxRepOpt1(String text) {
        int arr [] = new int [26];
        for(int a=0;a<text.length();a++){
            arr[text.charAt(a)-'a']++;
        }
        int i=0;
        int len=0;
        int n = text.length();
        while(i<n){
            int j=i;
            while(j<n&&text.charAt(j)==text.charAt(i)){
                ++j;
            }
            int block1 = j-i;
            int k = j+1;
            while(k<n&&text.charAt(k)==text.charAt(i)){
                ++k;
            }
            int block2 = k-j-1;
            len = Math.max(len,Math.min(block1+block2+1,arr[text.charAt(i)-'a']));
            i=j;
        }
        return len;
    }
}
