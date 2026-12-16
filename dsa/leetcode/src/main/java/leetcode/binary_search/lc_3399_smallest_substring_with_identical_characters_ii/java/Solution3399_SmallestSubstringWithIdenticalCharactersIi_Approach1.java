package leetcode.binary_search.lc_3399_smallest_substring_with_identical_characters_ii.java;

// Problem: Smallest Substring With Identical Characters II
// Approach 1/3: Explained | Java | 100% faster 🔥 |  Time complexity n * log(n) * log (n) |  SC O (1)
// Source: https://leetcode.com/problems/smallest-substring-with-identical-characters-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3399 - Smallest Substring With Identical Characters II (Hard)
 *
 * You are given a binary string s of length n and an integer numOps.
 *
 * You are allowed to perform the following operation on s at most numOps times:
 *
 * - Select any index i (where 0 <= i < n) and flip s[i]. If s[i] == '1', change s[i] to '0' and vice versa.
 *
 * You need to minimize the length of the longest substring of s such that all the characters in the
 * substring are identical.
 *
 * Return the minimum length after the operations.
 *
 * Example 1:
 *
 * Input: s = "000001", numOps = 1
 *
 * Output: 2
 *
 * Explanation:
 *
 * By changing s[2] to '1', s becomes "001001". The longest substrings with identical characters are s[0..1]
 * and s[3..4].
 *
 * Example 2:
 *
 * Input: s = "0000", numOps = 2
 *
 * Output: 1
 *
 * Explanation:
 *
 * By changing s[0] and s[2] to '1', s becomes "1010".
 *
 * Example 3:
 *
 * Input: s = "0101", numOps = 0
 *
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= n == s.length <= 10^5
 *
 * - s consists only of '0' and '1'.
 *
 * - 0 <= numOps <= n
 */
public class Solution3399_SmallestSubstringWithIdenticalCharactersIi_Approach1 {
    public int minLength(String s, int k) {
        char chars[] = s.toCharArray();
        int l = 1;
        int r = s.length();
        int ans = 0;

        while(l <= r ) {
            int mid = ( r + l) >> 1;
            if(isValidLength(mid, chars, k)) {
                ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return ans;
    }

   boolean isValidLength(int len, char chars[], int ops) {
    if(len == 1) {
       return alternatingString(chars, ops);
    }
    int idx = 0;
    while(idx < chars.length) {
        int reps = identicalCharacters(chars, idx); // gives the length of repeating ch
        int used = performOperations(len, reps, ops);
        ops = ops - used;
        if(ops < 0) {
            return false;
        }
        idx += reps;
    }
    return true;
  }

  int identicalCharacters(char chars[], int idx) {
      int count = 0;
      int start = idx;
      while(idx < chars.length && chars[start] == chars[idx]) {
          count++;
          idx++;
      }
      return count;
      
  }

  int performOperations(int len, int reps , int k) {
    if(reps <= len) {
        return 0;
    }
    int l = 0; 
    int r = k;
    int ans = k + 1;
    while(l <= r) {
        int mid = (l + r) >> 1;
        if((reps/ (mid + 1)) <= len) {
            ans = mid;
            r = mid - 1;
        } else {
            l = mid + 1;
        }
    }
    return ans;
  }

    
   boolean alternatingString(char chars[], int ops) {
        return ops >= Math.min(countMissMatch(chars, 0), countMissMatch(chars, 1));
   }
    int countMissMatch(char chars[], int start) {
        int count = 0;
        for(char ch : chars) {
            if(start != (ch - '0')) {
                count++;
            }
            start = 1 - start;
        }
        return count;
    }
}
