package leetcode.math_bits.lc_0906_super_palindromes.java;

// Problem: Super Palindromes
// Approach 2/2: Super Palindromes
// Source: https://leetcode.com/problems/super-palindromes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #906 - Super Palindromes (Hard)
 *
 * Let's say a positive integer is a super-palindrome if it is a palindrome, and it is also the square of a
 * palindrome.
 *
 * Given two positive integers left and right represented as strings, return the number of super-palindromes
 * integers in the inclusive range [left, right].
 *
 * Example 1:
 *
 * Input: left = "4", right = "1000"
 * Output: 4
 * Explanation: 4, 9, 121, and 484 are superpalindromes.
 * Note that 676 is not a superpalindrome: 26 * 26 = 676, but 26 is not a palindrome.
 *
 * Example 2:
 *
 * Input: left = "1", right = "2"
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= left.length, right.length <= 18
 *
 * - left and right consist of only digits.
 *
 * - left and right cannot have leading zeros.
 *
 * - left and right represent integers in the range [1, 10^18 - 1].
 *
 * - left is less than or equal to right.
 */
public class Solution0906_SuperPalindromes_Approach2 {
    static List<Long> palindromes = new ArrayList<>();
    public int superpalindromesInRange(String left, String right) {

        if(palindromes.size() == 0)
            getPalindromes(1, (long)1e18 - 1);

        int ans = 0;
        long low = Long.parseLong(left), high = Long.parseLong(right);
        for(long x:palindromes){
            if(x >= low && x <= high)
                ans++;
        }

        return ans;
    }

    public static void getPalindromes(long left, long right) {

        int low =  (int) Math.ceil(Math.sqrt(left));
        int high = (int) Math.floor(Math.sqrt(right));

        int n = Integer.toString(high).length();
    
        palindromes.add(9L);
        
        StringBuilder s = new StringBuilder();
        dfs(low, high, n, s);
        for(char c = '0'; c <= '2'; ++c){
            s.append(c);
            dfs(low, high, n, s);
            s.deleteCharAt(s.length() - 1);
        }
    }

    static void dfs(int low, int high, int n, StringBuilder s){
       
        if(s.length() > n) return;

        if(s.length() > 0 && s.charAt(0) != '0'){
            long x = Long.parseLong(s.toString());
            if(x > high) return;
            if(x >= low && isPalindrome(x * x))
                palindromes.add(x * x);
        }

        for(char c = '0'; c <= '2'; ++c){
            s.insert(0, c);
            s.append(c);
            dfs(low, high, n, s);
            s.deleteCharAt(0);
            s.deleteCharAt(s.length() - 1);
        }

    }

    static boolean isPalindrome(long x){
        String s = Long.toString(x);
        int left = 0, right = s.length() - 1;
        while(left < right){
            if(s.charAt(left++) != s.charAt(right--))
                return false;
        }

        return true;
    }
}
