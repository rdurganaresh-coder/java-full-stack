package leetcode.dp.lc_2002_maximum_product_of_the_length_of_two_palindromic_subsequences.java;

// Problem: Maximum Product of the Length of Two Palindromic Subsequences
// Approach 1/2: Easy to understand solution
// Source: https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-subsequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2002 - Maximum Product of the Length of Two Palindromic Subsequences (Medium)
 *
 * Given a string s, find two disjoint palindromic subsequences of s such that the product of their lengths
 * is maximized. The two subsequences are disjoint if they do not both pick a character at the same index.
 *
 * Return the maximum possible product of the lengths of the two palindromic subsequences.
 *
 * A subsequence is a string that can be derived from another string by deleting some or no characters
 * without changing the order of the remaining characters. A string is palindromic if it reads the same
 * forward and backward.
 *
 * Example 1:
 *
 * Input: s = "leetcodecom"
 * Output: 9
 * Explanation: An optimal solution is to choose "ete" for the 1^st subsequence and "cdc" for the 2^nd
 * subsequence.
 * The product of their lengths is: 3 * 3 = 9.
 *
 * Example 2:
 *
 * Input: s = "bb"
 * Output: 1
 * Explanation: An optimal solution is to choose "b" (the first character) for the 1^st subsequence and "b"
 * (the second character) for the 2^nd subsequence.
 * The product of their lengths is: 1 * 1 = 1.
 *
 * Example 3:
 *
 * Input: s = "accbcaxxcxx"
 * Output: 25
 * Explanation: An optimal solution is to choose "accca" for the 1^st subsequence and "xxcxx" for the 2^nd
 * subsequence.
 * The product of their lengths is: 5 * 5 = 25.
 *
 * Constraints:
 *
 * - 2 <= s.length <= 12
 *
 * - s consists of lowercase English letters only.
 */
public class Solution2002_MaximumProductOfTheLengthOfTwoPalindromicSubsequences_Approach1 {
    int res =0;
    public int maxProduct(String s) {
        char[] strArr = s.toCharArray();
        dfs(strArr , 0, "" ,"");
        return res; 
     }
     public void dfs(char[] strArr , int i , String s1 , String s2){
        if(i>=strArr.length){
        if(isPalindrom(s1) && isPalindrom(s2)){
            res = Math.max(res , s1.length()*s2.length());
        }
            return;
        }
        dfs(strArr , i+1 , s1+ strArr[i] , s2);
         dfs(strArr , i+1 , s1 , s2+ strArr[i]);
          dfs(strArr , i+1 , s1 , s2);
     }
     public boolean isPalindrom(String str){
        int j= str.length()-1;
        char[] strArr = str.toCharArray();
        for(int i=0;i< str.length() ;i++){
            if(strArr[i] != strArr[j]){
                return false;
            }
            j--;
        }
        return true;
     }
}
