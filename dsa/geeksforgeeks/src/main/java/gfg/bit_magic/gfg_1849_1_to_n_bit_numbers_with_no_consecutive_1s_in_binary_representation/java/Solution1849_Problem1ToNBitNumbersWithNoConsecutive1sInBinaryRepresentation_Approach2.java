package gfg.bit_magic.gfg_1849_1_to_n_bit_numbers_with_no_consecutive_1s_in_binary_representation.java;

// Problem: 1 To N Bit Numbers With No Consecutive 1s In Binary Representation
// Source: https://www.geeksforgeeks.org/1-to-n-bit-numbers-with-no-consecutive-1s-in-binary-representation/

import java.util.*;
import java.util.ArrayList;

/**
 * Given a number n, find all 1 to n bit numbers with no consecutive 1's in their binary
 * representation.
 * Examples:
 * Input: n = 3Output: [1, 2, 4, 5]Explanation: The binary representations of the numbers from 1 to 7
 * are 1, 10, 11, 100, 101, 110, and 111. Among these, 3 (11), 6 (110), and 7 (111) contain consecutive
 * 1's.
 * Input: n = 2Output: [1, 2]Explanation: The binary representations of the numbers from 1 to 3 are 1,
 * 10, and 11. Among these, 3 (11) contains consecutive 1's in its binary representation.
 * Table of Content
 * [Naive Approach] Brute Force Check - O(2n x n) Time and O(2n) Space
 * [Expected Approach] DFS with Constraint - O(2n) Time and O(2n) Space
 */
public class Solution1849_Problem1ToNBitNumbersWithNoConsecutive1sInBinaryRepresentation_Approach2 {
    
    // Build valid numbers one bit at a time
    static void dfs(int pos, int n, int prevBit, int num, ArrayList<Integer> ans) {
        // A complete n-bit number is formed
        if (pos == n) {
            ans.add(num);
            return;
        }
        
        // Place 0
        dfs(pos + 1, n, 0, num << 1, ans);
        
        // Place 1 only if previous bit is 0
        if (prevBit == 0) {
            dfs(pos + 1, n, 1, (num << 1) | 1, ans);
        }
    }
    
    // Returns all n-bit numbers having no consecutive 1's
    static ArrayList<Integer> noConsecutiveOnes(int n) {
        ArrayList<Integer> ans = new ArrayList<>();
        dfs(0, n, 0, 0, ans);
        
        // Remove 0 if only positive numbers are required
        ans.remove(Integer.valueOf(0));
        
        return ans;
    }
    
    public static void main(String[] args) {
        int n = 3;
        
        ArrayList<Integer> ans = noConsecutiveOnes(n);
        
        for (int x : ans) {
            System.out.print(x + " ");
        }
    }
}
