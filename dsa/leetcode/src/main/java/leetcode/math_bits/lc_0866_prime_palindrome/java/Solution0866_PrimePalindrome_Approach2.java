package leetcode.math_bits.lc_0866_prime_palindrome.java;

// Problem: Prime Palindrome
// Approach 2/2: Just a little bit of try hard
// Source: https://leetcode.com/problems/prime-palindrome/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #866 - Prime Palindrome (Medium)
 *
 * Given an integer n, return the smallest prime palindrome greater than or equal to n.
 *
 * An integer is prime if it has exactly two divisors: 1 and itself. Note that 1 is not a prime number.
 *
 * - For example, 2, 3, 5, 7, 11, and 13 are all primes.
 *
 * An integer is a palindrome if it reads the same from left to right as it does from right to left.
 *
 * - For example, 101 and 12321 are palindromes.
 *
 * The test cases are generated so that the answer always exists and is in the range [2, 2 * 10^8].
 *
 * Example 1:
 *
 * Input: n = 6
 * Output: 7
 *
 * Example 2:
 *
 * Input: n = 8
 * Output: 11
 *
 * Example 3:
 *
 * Input: n = 13
 * Output: 101
 *
 * Constraints:
 *
 * - 1 <= n <= 10^8
 */
public class Solution0866_PrimePalindrome_Approach2 {
    public static boolean isPrime(int x) {
        if (x < 2) {
            return false;
        }
        for (int i = 2;i*i<=x;i++) {
            if (x%i == 0) {
                return false;
            }
        }
        return true;
    }
    public static boolean isPalindrome(int x) {
        String s = Integer.toString(x);
        for (int i = 0;i<s.length()/2;i++) {
            if (s.charAt(i) != s.charAt(s.length()-1-i)) {
                return false;
            }
        }
        return true;
    }
    public int primePalindrome(int n) {
        if (n >= 9989900) {
            return 100030001;
        }
        
        int ans = n;
        while (true) {
            if (isPrime(n) && isPalindrome(n)) {
                ans = n;
                break;
            }
            n++;
        }
        return ans;
    }
}
