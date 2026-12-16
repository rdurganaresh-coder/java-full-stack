package leetcode.trees.lc_1316_distinct_echo_substrings.java;

// Problem: Distinct Echo Substrings
// Approach 1/3: Easiest Java Solution!!!
// Source: https://leetcode.com/problems/distinct-echo-substrings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1316 - Distinct Echo Substrings (Hard)
 *
 * Return the number of distinct non-empty substrings of text that can be written as the concatenation of
 * some string with itself (i.e. it can be written as a + a where a is some string).
 *
 * Example 1:
 *
 * Input: text = "abcabcabc"
 * Output: 3
 * Explanation: The 3 substrings are "abcabc", "bcabca" and "cabcab".
 *
 * Example 2:
 *
 * Input: text = "leetcodeleetcode"
 * Output: 2
 * Explanation: The 2 substrings are "ee" and "leetcodeleetcode".
 *
 * Constraints:
 *
 * - 1 <= text.length <= 2000
 *
 * - text has only lowercase English letters.
 */
public class Solution1316_DistinctEchoSubstrings_Approach1 {
    public int distinctEchoSubstrings(String text) {
        int n = text.length();
        Set<String> set = new HashSet<>();
        for(int start = 0;start<n-1;start++)
        {
            for(int end=start+1;end<n;end++)
            {
                if((end-start) % 2 != 0)
                {
                if(palindrome(text,start,end))
                {
                    String s = text.substring(start,end+1);
                    set.add(s);
                }
                }
            }
        }
        return set.size();
    }
    boolean palindrome(String text,int start,int end)
    {
        int mid = start+((end-start)/2 + 1);
        while(mid<=end)
        {
            if(text.charAt(start)!=text.charAt(mid))return false;
            start++;
            mid++;
        }
        return true;
    }
}
