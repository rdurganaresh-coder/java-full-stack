package leetcode.trees.lc_3291_minimum_number_of_valid_strings_to_form_target_i.java;

// Problem: Minimum Number of Valid Strings to Form Target I
// Approach 1/1: java solution || Trie
// Source: https://leetcode.com/problems/minimum-number-of-valid-strings-to-form-target-i/

import java.util.*;

class Trie{
    List<List<Integer>> list;
    public Trie(){
        list = new ArrayList<>();
        
        list.add(new ArrayList<>());
        for(int i=0; i<26; i++){
            list.get(0).add(-1);
        }
    }
    
    public void insert(String word){
        int curr = 0;
        for(char ch:word.toCharArray()){
            int idx = ch-'a';
            if(list.get(curr).get(idx)==-1){
                list.get(curr).set(idx, list.size());
                
                List<Integer> newl = new ArrayList<>();
                for(int i=0; i<26; i++){
                    newl.add(-1);
                }
                list.add(newl);
            }
            curr = list.get(curr).get(idx);
        }
    }
    
    public int findPrefix(String target, int start, int[] dp){
        int current = 0;
        for (int i = start; i < target.length(); i++) {
            int index = target.charAt(i) - 'a';
            if (list.get(current).get(index) == -1) {
                return -1;
            }
            current = list.get(current).get(index);
            dp[i + 1] = Math.min(dp[i + 1], dp[start] + 1);
        }
        return dp[target.length()];
    }
}


/**
 * [PROBLEM STATEMENT]
 * #3291 - Minimum Number of Valid Strings to Form Target I (Medium)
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
 * - 1 <= words[i].length <= 5 * 10^3
 *
 * - The input is generated such that sum(words[i].length) <= 10^5.
 *
 * - words[i] consists only of lowercase English letters.
 *
 * - 1 <= target.length <= 5 * 10^3
 *
 * - target consists only of lowercase English letters.
 */
public class Solution3291_MinimumNumberOfValidStringsToFormTargetI{
    public int minValidStrings(String[] words, String target) {
        Trie trie = new Trie();
        for(String word:words){
            trie.insert(word);
        }
        
        int[] dp = new int[target.length()+1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        
        dp[0]=0;
        for(int i=0; i<target.length(); i++){
            if(dp[i]!=Integer.MAX_VALUE){
                trie.findPrefix(target, i, dp);
            }
        }
        return dp[target.length()]==Integer.MAX_VALUE?-1:dp[target.length()];
    }
}
