package leetcode.math_bits.lc_3556_sum_of_largest_prime_substrings.java;

// Problem: Sum of Largest Prime Substrings
// Approach 2/3: [Python3/C++/Java/Go] BruteForce - Simple Solution
// Source: https://leetcode.com/problems/sum-of-largest-prime-substrings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3556 - Sum of Largest Prime Substrings (Medium)
 *
 * Given a string s, find the sum of the 3 largest unique prime numbers that can be formed using any of its
 * substrings.
 *
 * Return the sum of the three largest unique prime numbers that can be formed. If fewer than three exist,
 * return the sum of all available primes. If no prime numbers can be formed, return 0.
 *
 * Note: Each prime number should be counted only once, even if it appears in multiple substrings.
 * Additionally, when converting a substring to an integer, any leading zeros are ignored.
 *
 * Example 1:
 *
 * Input: s = "12234"
 *
 * Output: 1469
 *
 * Explanation:
 *
 * - The unique prime numbers formed from the substrings of "12234" are 2, 3, 23, 223, and 1223.
 *
 * - The 3 largest primes are 1223, 223, and 23. Their sum is 1469.
 *
 * Example 2:
 *
 * Input: s = "111"
 *
 * Output: 11
 *
 * Explanation:
 *
 * - The unique prime number formed from the substrings of "111" is 11.
 *
 * - Since there is only one prime number, the sum is 11.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10
 *
 * - s consists of only digits.
 */
public class Solution3556_SumOfLargestPrimeSubstrings_Approach2 {
    private boolean isPrime(long num) {
        if (num <= 1) {
            return false;
        }
        if (num <= 3) {
            return true;
        }
        if (num % 2 == 0 || num % 3 == 0) {
            return false;
        }
        for (long i = 5; i * i <= num; i = i + 6) {
            if (num % i == 0 || num % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    public long sumOfLargestPrimes(String s) {
        Set<Long> primesFound = new HashSet<>();
        int n = s.length();

        if (n == 0) {
            return 0;
        }

        for (int i = 0; i < n; ++i) {
            long currentNum = s.charAt(i) - '0';

            if (isPrime(currentNum)) {
                primesFound.add(currentNum);
            }

            for (int j = i + 1; j < n; ++j) {
                int digit = s.charAt(j) - '0';
                if (currentNum > Long.MAX_VALUE / 10 || 
                    (currentNum == Long.MAX_VALUE / 10 && digit > Long.MAX_VALUE % 10)) {
                    break; 
                }
                
                currentNum = currentNum * 10 + digit;
                if (isPrime(currentNum)) {
                    primesFound.add(currentNum);
                }
            }
        }

        if (primesFound.isEmpty()) {
            return 0;
        }

        List<Long> sortedPrimes = new ArrayList<>(primesFound);
        
        sortedPrimes.sort(Collections.reverseOrder());

        long sumOfTopPrimes = 0;
        int count = 0;
        for (long p : sortedPrimes) {
            if (count < 3) {
                sumOfTopPrimes += p;
                count++;
            } else {
                break;
            }
        }

        return sumOfTopPrimes;
    }
}
