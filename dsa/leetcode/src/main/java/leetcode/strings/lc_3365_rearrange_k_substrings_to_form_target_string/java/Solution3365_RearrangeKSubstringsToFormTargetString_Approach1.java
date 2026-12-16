package leetcode.strings.lc_3365_rearrange_k_substrings_to_form_target_string.java;

// Problem: Rearrange K Substrings to Form Target String
// Approach 1/3: Mohan's Solution🔥|| Rearrange String into Equal Substrings || HashMap Frequency Matching
// Source: https://leetcode.com/problems/rearrange-k-substrings-to-form-target-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3365 - Rearrange K Substrings to Form Target String (Medium)
 *
 * You are given two strings s and t, both of which are anagrams of each other, and an integer k.
 *
 * Your task is to determine whether it is possible to split the string s into k equal-sized substrings,
 * rearrange the substrings, and concatenate them in any order to create a new string that matches the given
 * string t.
 *
 * Return true if this is possible, otherwise, return false.
 *
 * An anagram is a word or phrase formed by rearranging the letters of a different word or phrase, using all
 * the original letters exactly once.
 *
 * A substring is a contiguous non-empty sequence of characters within a string.
 *
 * Example 1:
 *
 * Input: s = "abcd", t = "cdab", k = 2
 *
 * Output: true
 *
 * Explanation:
 *
 * - Split s into 2 substrings of length 2: ["ab", "cd"].
 *
 * - Rearranging these substrings as ["cd", "ab"], and then concatenating them results in "cdab", which
 * matches t.
 *
 * Example 2:
 *
 * Input: s = "aabbcc", t = "bbaacc", k = 3
 *
 * Output: true
 *
 * Explanation:
 *
 * - Split s into 3 substrings of length 2: ["aa", "bb", "cc"].
 *
 * - Rearranging these substrings as ["bb", "aa", "cc"], and then concatenating them results in "bbaacc",
 * which matches t.
 *
 * Example 3:
 *
 * Input: s = "aabbcc", t = "bbaacc", k = 2
 *
 * Output: false
 *
 * Explanation:
 *
 * - Split s into 2 substrings of length 3: ["aab", "bcc"].
 *
 * - These substrings cannot be rearranged to form t = "bbaacc", so the output is false.
 *
 * Constraints:
 *
 * - 1 <= s.length == t.length <= 2 * 10^5
 *
 * - 1 <= k <= s.length
 *
 * - s.length is divisible by k.
 *
 * - s and t consist only of lowercase English letters.
 *
 * - The input is generated such that s and t are anagrams of each other.
 */
public class Solution3365_RearrangeKSubstringsToFormTargetString_Approach1 {
    public boolean isPossibleToRearrange(String s, String t, int k) {
        HashMap<String,Integer>hm=new HashMap<>();
        if(s.length()!=t.length())return false;
        int part=s.length()/k;
        for(int st=0,end=part;end<=s.length();st+=part,end+=part){
            hm.put(s.substring(st,end),hm.getOrDefault(s.substring(st,end),0)+1);
        }
        for(int st=0,end=part;end<=s.length();st+=part,end+=part){
            String sub=t.substring(st,end);
            if(!hm.containsKey(sub))return false;
            hm.put(sub,hm.get(sub)-1);
            if(hm.get(sub)==0)hm.remove(sub);
        }
        return hm.size()==0;
    }
}
