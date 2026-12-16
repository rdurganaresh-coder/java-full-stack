package leetcode.trees.lc_3292_minimum_number_of_valid_strings_to_form_target_ii.java;

// Problem: Minimum Number of Valid Strings to Form Target II
// Approach 1/2: Minimum Number of Valid Strings to Form Target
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
public class Solution3292_MinimumNumberOfValidStringsToFormTargetIi_Approach1 {
    public int minValidStrings(String[] words,String target){
        int total=0;
        for(String w:words) total+=w.length();
        int maxNodes=total+1,alpha=26;
        int[] next=new int[maxNodes*alpha];
        int[] fail=new int[maxNodes];
        int[] depth=new int[maxNodes];
        int nodes=1; 
        for(String w:words){
            int u=0;
            for(int k=0;k<w.length();k++){
                int c=w.charAt(k)-'a';
                int idx=u*alpha+c;
                if(next[idx]==0){
                    next[idx]=nodes;
                    depth[nodes]=depth[u]+1;
                    nodes++;
                }
                u=next[idx];
            }
        }
        int[] q=new int[nodes];
        int h=0,t=0;
        for(int c=0;c<alpha;c++){
            int v=next[c];
            if(v!=0){ fail[v]=0; q[t++]=v; }
        }
        while(h<t){
            int u=q[h++];
            for(int c=0;c<alpha;c++){
                int v=next[u*alpha+c];
                if(v!=0){
                    int f=fail[u];
                    while(f>0&&next[f*alpha+c]==0) f=fail[f];
                    if(next[f*alpha+c]!=0) f=next[f*alpha+c];
                    fail[v]=f;
                    q[t++]=v;
                }
            }
        }
        int n=target.length();
        int[] len=new int[n];
        int state=0;
        for(int j=0;j<n;j++){
            int c=target.charAt(j)-'a';
            while(state>0&&next[state*alpha+c]==0) state=fail[state];
            if(next[state*alpha+c]!=0) state=next[state*alpha+c];
            else state=0;
            len[j]=depth[state];
        }
        int ans=0,i=0,p=0,far=-1;
        while(i<n){
            while(p<n && (len[p]>0 ? p-len[p]+1 : p+1) <= i){
                far=Math.max(far,p);
                p++;
            }
            if(far<i) return -1;
            i=far+1;
            ans++;
        }
        return ans;
    }
}
