package leetcode.dp.lc_1531_string_compression_ii.java;

// Problem: String Compression II
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/string-compression-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1531 - String Compression II (Hard)
 *
 * Run-length encoding is a string compression method that works by replacing consecutive identical
 * characters (repeated 2 or more times) with the concatenation of the character and the number marking the
 * count of the characters (length of the run). For example, to compress the string "aabccc" we replace "aa"
 * by "a2" and replace "ccc" by "c3". Thus the compressed string becomes "a2bc3".
 *
 * Notice that in this problem, we are not adding '1' after single characters.
 *
 * Given a string s and an integer k. You need to delete at most k characters from s such that the run-
 * length encoded version of s has minimum length.
 *
 * Find the minimum length of the run-length encoded version of s after deleting at most k characters.
 *
 * Example 1:
 *
 * Input: s = "aaabcccd", k = 2
 * Output: 4
 * Explanation: Compressing s without deleting anything will give us "a3bc3d" of length 6. Deleting any of
 * the characters 'a' or 'c' would at most decrease the length of the compressed string to 5, for instance
 * delete 2 'a' then we will have s = "abcccd" which compressed is abc3d. Therefore, the optimal way is to
 * delete 'b' and 'd', then the compressed version of s will be "a3c3" of length 4.
 *
 * Example 2:
 *
 * Input: s = "aabbaa", k = 2
 * Output: 2
 * Explanation: If we delete both 'b' characters, the resulting compressed string would be "a4" of length 2.
 *
 * Example 3:
 *
 * Input: s = "aaaaaaaaaaa", k = 0
 * Output: 3
 * Explanation: Since k is zero, we cannot delete anything. The compressed string is "a11" of length 3.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 100
 *
 * - 0 <= k <= s.length
 *
 * - s contains only lowercase English letters.
 */
public class Solution1531_StringCompressionIi {
    Map<String, Integer> cache;
   
    public int getLengthOfOptimalCompression(String s, int k) {
        cache = new HashMap<>();
        return count(0, k, '\0', 0, s);
    }
    private int count(int i, int k, char prev, int prev_count, String s){
        String curr_state = i + "," + k + "," + prev + "," + prev_count;

        if(cache.containsKey(curr_state))
            return cache.get(curr_state);
        if(k < 0)
            return Integer.MAX_VALUE;
        if(i == s.length())
            return 0;

        int res = -1;    
        if(s.charAt(i) == prev){
            int incr = (prev_count == 1 || prev_count == 9 || prev_count == 99)? 1: 0;
            res = incr + count(i + 1, k, prev, prev_count + 1, s);
        }
        else{
            res = Math.min(count(i + 1, k - 1, prev, prev_count, s), 
                            1 + count(i + 1, k, s.charAt(i), 1, s));
        }
        cache.put(curr_state, res);
        return res;             
    }
}
