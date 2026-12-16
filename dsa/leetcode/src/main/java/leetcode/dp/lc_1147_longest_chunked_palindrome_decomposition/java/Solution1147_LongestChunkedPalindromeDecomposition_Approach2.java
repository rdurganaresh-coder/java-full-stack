package leetcode.dp.lc_1147_longest_chunked_palindrome_decomposition.java;

// Problem: Longest Chunked Palindrome Decomposition
// Approach 2/2: BEGINNER FRIENDLY SOLUTION !!!!!!!!
// Source: https://leetcode.com/problems/longest-chunked-palindrome-decomposition/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1147 - Longest Chunked Palindrome Decomposition (Hard)
 *
 * You are given a string text. You should split it to k substrings (subtext_1, subtext_2, ..., subtext_k)
 * such that:
 *
 * - subtext_i is a non-empty string.
 *
 * - The concatenation of all the substrings is equal to text (i.e., subtext_1 + subtext_2 + ... + subtext_k
 * == text).
 *
 * - subtext_i == subtext_k - i + 1 for all valid values of i (i.e., 1 <= i <= k).
 *
 * Return the largest possible value of k.
 *
 * Example 1:
 *
 * Input: text = "ghiabcdefhelloadamhelloabcdefghi"
 * Output: 7
 * Explanation: We can split the string on "(ghi)(abcdef)(hello)(adam)(hello)(abcdef)(ghi)".
 *
 * Example 2:
 *
 * Input: text = "merchant"
 * Output: 1
 * Explanation: We can split the string on "(merchant)".
 *
 * Example 3:
 *
 * Input: text = "antaprezatepzapreanta"
 * Output: 11
 * Explanation: We can split the string on "(a)(nt)(a)(pre)(za)(tep)(za)(pre)(a)(nt)(a)".
 *
 * Constraints:
 *
 * - 1 <= text.length <= 1000
 *
 * - text consists only of lowercase English characters.
 */
public class Solution1147_LongestChunkedPalindromeDecomposition_Approach2 {
    public int longestDecomposition(String text) {

        int left=0; int right=text.length()-1;
        int cnt=0;

        StringBuilder sb1=new StringBuilder();
        StringBuilder sb2=new StringBuilder();

        while(left <= right)
        {
            sb1.append(text.charAt(left));
            sb2.append(text.charAt(right));

            if((sb1.toString()).equals(sb2.reverse().toString()))
            {
                if(left == right) cnt += 1;
                else cnt+=2;
                
                sb1.setLength(0);
                sb2.setLength(0);
            }
            else{
                sb2.reverse();
            }
            left++;
            right--;
        }

        if(sb1.length()>0) cnt += 1;
        return cnt;       
    }
}
