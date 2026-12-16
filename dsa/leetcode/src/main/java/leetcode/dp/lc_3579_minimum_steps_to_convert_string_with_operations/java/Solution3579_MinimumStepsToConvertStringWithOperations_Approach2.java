package leetcode.dp.lc_3579_minimum_steps_to_convert_string_with_operations.java;

// Problem: Minimum Steps to Convert String with Operations
// Approach 2/3: DP | n^3 | Java
// Source: https://leetcode.com/problems/minimum-steps-to-convert-string-with-operations/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3579 - Minimum Steps to Convert String with Operations (Hard)
 *
 * You are given two strings, word1 and word2, of equal length. You need to transform word1 into word2.
 *
 * For this, divide word1 into one or more contiguous substrings. For each substring substr you can perform
 * the following operations:
 *
 * -
 *
 * Replace: Replace the character at any one index of substr with another lowercase English letter.
 *
 * -
 *
 * Swap: Swap any two characters in substr.
 *
 * -
 *
 * Reverse Substring: Reverse substr.
 *
 * Each of these counts as one operation and each character of each substring can be used in each type of
 * operation at most once (i.e. no single index may be involved in more than one replace, one swap, or one
 * reverse).
 *
 * Return the minimum number of operations required to transform word1 into word2.
 *
 * Example 1:
 *
 * Input: word1 = "abcdf", word2 = "dacbe"
 *
 * Output: 4
 *
 * Explanation:
 *
 * Divide word1 into "ab", "c", and "df". The operations are:
 *
 * - For the substring "ab",
 *
 * - Perform operation of type 3 on "ab" -> "ba".
 *
 * - Perform operation of type 1 on "ba" -> "da".
 *
 * - For the substring "c" do no operations.
 *
 * - For the substring "df",
 *
 * - Perform operation of type 1 on "df" -> "bf".
 *
 * - Perform operation of type 1 on "bf" -> "be".
 *
 * Example 2:
 *
 * Input: word1 = "abceded", word2 = "baecfef"
 *
 * Output: 4
 *
 * Explanation:
 *
 * Divide word1 into "ab", "ce", and "ded". The operations are:
 *
 * - For the substring "ab",
 *
 * - Perform operation of type 2 on "ab" -> "ba".
 *
 * - For the substring "ce",
 *
 * - Perform operation of type 2 on "ce" -> "ec".
 *
 * - For the substring "ded",
 *
 * - Perform operation of type 1 on "ded" -> "fed".
 *
 * - Perform operation of type 1 on "fed" -> "fef".
 *
 * Example 3:
 *
 * Input: word1 = "abcdef", word2 = "fedabc"
 *
 * Output: 2
 *
 * Explanation:
 *
 * Divide word1 into "abcdef". The operations are:
 *
 * - For the substring "abcdef",
 *
 * - Perform operation of type 3 on "abcdef" -> "fedcba".
 *
 * - Perform operation of type 2 on "fedcba" -> "fedabc".
 *
 * Constraints:
 *
 * - 1 <= word1.length == word2.length <= 100
 *
 * - word1 and word2 consist only of lowercase English letters.
 */
public class Solution3579_MinimumStepsToConvertStringWithOperations_Approach2 {
    public int minOperations(String word1, String word2) {
        int dp[]=new int[word1.length()];
        Arrays.fill(dp,-1);
        return fn(0,word1,word2,dp);
    }
    int fn(int ind,String word1,String word2,int dp[]){
        if(ind==word1.length()){
            return 0;
        }
        if(dp[ind]!=-1){
            return dp[ind];
        }
        int ans=Integer.MAX_VALUE;
        StringBuilder sb=new StringBuilder();
        StringBuilder sb2=new StringBuilder();
        for(int i=ind;i<word1.length();i++){
            sb.append(word1.charAt(i));
            sb2.append(word2.charAt(i));
            ans=Math.min(ans,minOper(sb.toString(),sb2.toString())+fn(i+1,word1,word2,dp));
        }
        return dp[ind]=ans;
    }
    int minOper(String word1,String word2){
        String reverse=new StringBuilder(word1).reverse().toString();
        return Math.min(minOperAfterreverse(word1,word2),1+minOperAfterreverse(reverse,word2));
    }
    int minOperAfterreverse(String word1,String word2){
        Map<String,Integer> mp=new HashMap<>();
        int ans=0;
        for(int i=0;i<word1.length();i++){
            if(word1.charAt(i)!=word2.charAt(i)){
                String s=word1.charAt(i)+""+word2.charAt(i);
                if(mp.containsKey(s)){
                    ans++;
                    int val=mp.get(s);
                    if(val==1){
                        mp.remove(s);
                    }
                    else{
                        mp.put(s,val-1);
                    }
                }
                else{
                    s=word2.charAt(i)+""+word1.charAt(i);
                    mp.put(s,mp.getOrDefault(s,0)+1);
                }
            }
        }
        for(int val:mp.values()){
            ans+=val;
        }
        return ans;
    }
}
