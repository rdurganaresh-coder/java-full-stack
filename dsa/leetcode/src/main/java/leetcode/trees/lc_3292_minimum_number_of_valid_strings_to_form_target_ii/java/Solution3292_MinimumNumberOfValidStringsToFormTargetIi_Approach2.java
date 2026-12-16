package leetcode.trees.lc_3292_minimum_number_of_valid_strings_to_form_target_ii.java;

// Problem: Minimum Number of Valid Strings to Form Target II
// Approach 2/2: Using kmp to store all the length of prefix and then dp
// Source: https://leetcode.com/problems/minimum-number-of-valid-strings-to-form-target-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3292 - Minimum Number of Valid Strings to Form Target II (Hard)
 *
 * You are given an array of strings words and a string target.
 *
 * A string x is called valid if x is a prefix of any string in words.
 *
 * Return the minimum number of valid strings that can be concatenated to form target. If it is not possible
 * to form target, return -1.
 *
 * Example 1:
 *
 * Input: words = ["abc","aaaaa","bcdef"], target = "aabcdabc"
 *
 * Output: 3
 *
 * Explanation:
 *
 * The target string can be formed by concatenating:
 *
 * - Prefix of length 2 of words[1], i.e. "aa".
 *
 * - Prefix of length 3 of words[2], i.e. "bcd".
 *
 * - Prefix of length 3 of words[0], i.e. "abc".
 *
 * Example 2:
 *
 * Input: words = ["abababab","ab"], target = "ababaababa"
 *
 * Output: 2
 *
 * Explanation:
 *
 * The target string can be formed by concatenating:
 *
 * - Prefix of length 5 of words[0], i.e. "ababa".
 *
 * - Prefix of length 5 of words[0], i.e. "ababa".
 *
 * Example 3:
 *
 * Input: words = ["abcdef"], target = "xyz"
 *
 * Output: -1
 *
 * Constraints:
 *
 * - 1 <= words.length <= 100
 *
 * - 1 <= words[i].length <= 5 * 10^4
 *
 * - The input is generated such that sum(words[i].length) <= 10^5.
 *
 * - words[i] consists only of lowercase English letters.
 *
 * - 1 <= target.length <= 5 * 10^4
 *
 * - target consists only of lowercase English letters.
 */
public class Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach2 {
    Integer[] dp;
    public int minValidStrings(String[] words, String target) {
        int n = target.length();
       dp=new Integer[target.length()];
    //    Arrays.fill(dp, Integer.MAX_VALUE);
//dp[0] = 0;

        List<List<Integer>> matches = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            matches.add(new ArrayList<>());
        }
        char[] targetChars = target.toCharArray();
        for (String word : words) {
            char[] wordChars = word.toCharArray();
            //System.out.println(words);
            int m = wordChars.length;
            int[] pi = new int[m];
            for (int i = 1, j = 0; i < m; i++) {
                while (j > 0 && wordChars[i] != wordChars[j]) {
                    j = pi[j - 1];
                }
                if (wordChars[i] == wordChars[j]) {
                    j++;
                }
                pi[i] = j;
            }

            for (int i = 0, j = 0; i < n; i++) {
                while (j > 0 && targetChars[i] != wordChars[j]) {
                    j = pi[j - 1];
                }
                if (targetChars[i] == wordChars[j]) {
                    j++;
                }
                if (j > 0) {
                    matches.get(i - j + 1).add(j);
                    if (j == m) {
                        j = pi[j - 1]; 
                    }
                }
            }
          
        }
     
        int ans=f(0,matches,words);
        if(ans>=Integer.MAX_VALUE/10)return -1;
        return ans;
    }
    public int f(int idx,List<List<Integer>> matches,String[]words){
       if(idx>=matches.size())return 0;
      if(dp[idx]!=null)return dp[idx];
        int ans=Integer.MAX_VALUE/10;
        for(int len:matches.get(idx)){
           ans=Math.min(ans,1+f(idx+len,matches,words));
        }
    //    ans=Math.min(ans,f(idx+1,matches));
        return dp[idx]=ans;

    }
}
