package leetcode.strings.lc_2937_make_three_strings_equal.java;

// Problem: Make Three Strings Equal
// Approach 2/2: Mohan's Solution🔥/\/\ ||Longest Common Prefix Logic||100🔥
// Source: https://leetcode.com/problems/make-three-strings-equal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2937 - Make Three Strings Equal (Easy)
 *
 * You are given three strings: s1, s2, and s3. In one operation you can choose one of these strings and
 * delete its rightmost character. Note that you cannot completely empty a string.
 *
 * Return the minimum number of operations required to make the strings equal. If it is impossible to make
 * them equal, return -1.
 *
 * Example 1:
 *
 * Input: s1 = "abc", s2 = "abb", s3 = "ab"
 *
 * Output: 2
 *
 * Explanation: Deleting the rightmost character from both s1 and s2 will result in three equal strings.
 *
 * Example 2:
 *
 * Input: s1 = "dac", s2 = "bac", s3 = "cac"
 *
 * Output: -1
 *
 * Explanation: Since the first letters of s1 and s2 differ, they cannot be made equal.
 *
 * Constraints:
 *
 * - 1 <= s1.length, s2.length, s3.length <= 100
 *
 * - s1, s2 and s3 consist only of lowercase English letters.
 */
public class Solution2937_MakeThreeStringsEqual_Approach2 {
    public int findMinimumOperations(String s1, String s2, String s3) {
        int i=0;
        int n=Math.min(s1.length(),Math.min(s2.length(),s3.length()));
        int ans=-1;
        for(i=0;i<n;i++){
            if(s1.charAt(i)==s2.charAt(i)&&s2.charAt(i)==s3.charAt(i)){
                continue;
            }
            break;
        }
        if(i==0){
            return -1;
        }
        ans=0;
        ans+=s1.length()-i;
        ans+=s2.length()-i;
        ans+=s3.length()-i;
        return ans;
    }
}
