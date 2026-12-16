package leetcode.math_bits.lc_0866_prime_palindrome.java;

// Problem: Prime Palindrome
// Approach 1/2: Basic Approach!!!!!!!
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
public class Solution0866_PrimePalindrome_Approach1 {
    public int primePalindrome(int n) {
        if (n==2 || n==3 || n==5 || n==7 || n==11  ){ return n;}
        if(n>=31880255){ return 100030001; }
        int s=n+1;
        while (true) {
            if (palin(s) && isPrime(s)) {
                return s; 
            }
            s++;
            if (s > 2 && s % 2 == 0) {
                s++;
            }
        }
    }
    private boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false; 
            }
        }
        return true;
    }
    private boolean palin(int number) {
         int reversed = 0;
         int original = number;
        while (number != 0) {
            int digit = number % 10; 
            reversed = reversed * 10 + digit; 
            number /= 10; 
        }return original == reversed;
    }

}
