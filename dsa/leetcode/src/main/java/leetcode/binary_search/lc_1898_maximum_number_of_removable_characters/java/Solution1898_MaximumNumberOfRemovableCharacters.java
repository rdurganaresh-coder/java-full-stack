package leetcode.binary_search.lc_1898_maximum_number_of_removable_characters.java;

// Problem: Maximum Number of Removable Characters
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/maximum-number-of-removable-characters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1898 - Maximum Number of Removable Characters (Medium)
 *
 * You are given two strings s and p where p is a subsequence of s. You are also given a distinct 0-indexed
 * integer array removable containing a subset of indices of s (s is also 0-indexed).
 *
 * You want to choose an integer k (0 <= k <= removable.length) such that, after removing k characters from
 * s using the first k indices in removable, p is still a subsequence of s. More formally, you will mark the
 * character at s[removable[i]] for each 0 <= i < k, then remove all marked characters and check if p is
 * still a subsequence.
 *
 * Return the maximum k you can choose such that p is still a subsequence of s after the removals.
 *
 * A subsequence of a string is a new string generated from the original string with some characters (can be
 * none) deleted without changing the relative order of the remaining characters.
 *
 * Example 1:
 *
 * Input: s = "abcacb", p = "ab", removable = [3,1,0]
 * Output: 2
 * Explanation: After removing the characters at indices 3 and 1, "abcacb" becomes "accb".
 * "ab" is a subsequence of "accb".
 * If we remove the characters at indices 3, 1, and 0, "abcacb" becomes "ccb", and "ab" is no longer a
 * subsequence.
 * Hence, the maximum k is 2.
 *
 * Example 2:
 *
 * Input: s = "abcbddddd", p = "abcd", removable = [3,2,1,4,5,6]
 * Output: 1
 * Explanation: After removing the character at index 3, "abcbddddd" becomes "abcddddd".
 * "abcd" is a subsequence of "abcddddd".
 *
 * Example 3:
 *
 * Input: s = "abcab", p = "abc", removable = [0,1,2,3,4]
 * Output: 0
 * Explanation: If you remove the first index in the array removable, "abc" is no longer a subsequence.
 *
 * Constraints:
 *
 * - 1 <= p.length <= s.length <= 10^5
 *
 * - 0 <= removable.length < s.length
 *
 * - 0 <= removable[i] < s.length
 *
 * - p is a subsequence of s.
 *
 * - s and p both consist of lowercase English letters.
 *
 * - The elements in removable are distinct.
 */
public class Solution1898_MaximumNumberOfRemovableCharacters {

    public int maximumRemovals(String s, String p, int[] removable) {
        int left =0;
        int right = removable.length -1;
        int result =0;
        while(left <= right){
            HashSet<Integer> removed = new HashSet<>();
            int mid = (left+right)/2;
            for(int i =0; i <= mid; i++){ // populate the hashset
                removed.add(removable[i]);
            }
            if(isSubseq(s,p,removed)){
                result = Math.max(result,mid+1);
                left = mid+1; // greedy try to find even a higher value
            }else{
                right = mid -1;
            }
        }
        return result;
    }

    private boolean isSubseq(String s , String subseq,HashSet<Integer> removed){
        int i1 =0;
        int i2 =0;
        while(i1 < s.length() && i2 < subseq.length()){
            if( s.charAt(i1) != subseq.charAt(i2) || removed.contains(i1) ){
                i1++;
            }else{
                i1++;
                i2++;
            }
        }
        return i2 == subseq.length();
    }
}
