package leetcode.dp.lc_1745_palindrome_partitioning_iv.java;

// Problem: Palindrome Partitioning IV
// Approach 1/1: Same as Palindrome partition 3.Easy Recursion
// Source: https://leetcode.com/problems/palindrome-partitioning-iv/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1745 - Palindrome Partitioning IV (Hard)
 *
 * Given a string s, return true if it is possible to split the string s into three non-empty palindromic
 * substrings. Otherwise, return false.
 *
 * A string is said to be palindrome if it the same string when reversed.
 *
 * Example 1:
 *
 * Input: s = "abcbdd"
 * Output: true
 * Explanation: "abcbdd" = "a" + "bcb" + "dd", and all three substrings are palindromes.
 *
 * Example 2:
 *
 * Input: s = "bcbddxy"
 * Output: false
 * Explanation: s cannot be split into 3 palindromes.
 *
 * Constraints:
 *
 * - 3 <= s.length <= 2000
 *
 * - s consists only of lowercase English letters.
 */
public class Solution1745_PalindromePartitioningIv {
    public boolean checkPartitioning(String s) {
        n = s.length(); memPartitions = new Boolean[n][n+1]; //k 1 based
        markPalindromes = new boolean[n][n];
        int k = 3;
        detectPalindromes(s);
        return partitionPossible(0,k,s);
    }
    Boolean[][] memPartitions; int n;
    boolean[][] markPalindromes;
    boolean partitionPossible(int start, int k, String s){
        if(k==0) return start >= n;
        if (memPartitions[start][k]!=null) return memPartitions[start][k];

        boolean partition = false;
        for(int middle=start; middle<=n-k; middle++){//early stop , before k letters
            boolean currPartition = markPalindromes[start][middle] &&
                    partitionPossible(middle+1, k-1,s); //explore this way
            partition = partition || currPartition; //check if any way can palindrome partition into 3 parts
        }
        return memPartitions[start][k] = partition;
    }
    private void detectPalindromes(String s){//constant time palindrome lookup table
        for (int l = 1; l <= n; l++) {
            for (int i = 0; i <= n-l; i++) {
                int j = i + l - 1;
                if (i==j) markPalindromes[i][j] = true;
                else markPalindromes[i][j] = (s.charAt(i) == s.charAt(j) && (l <= 2 || markPalindromes[i + 1][j - 1]));
            }
        }
    }
}
