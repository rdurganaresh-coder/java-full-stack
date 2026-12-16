package leetcode.math_bits.lc_1390_four_divisors.java;

// Problem: Four Divisors
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/four-divisors/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1390 - Four Divisors (Medium)
 *
 * Given an integer array nums, return the sum of divisors of the integers in that array that have exactly
 * four divisors. If there is no such integer in the array, return 0.
 *
 * Example 1:
 *
 * Input: nums = [21,4,7]
 * Output: 32
 * Explanation:
 * 21 has 4 divisors: 1, 3, 7, 21
 * 4 has 3 divisors: 1, 2, 4
 * 7 has 2 divisors: 1, 7
 * The answer is the sum of divisors of 21 only.
 *
 * Example 2:
 *
 * Input: nums = [21,21]
 * Output: 64
 *
 * Example 3:
 *
 * Input: nums = [1,2,3,4,5]
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^4
 *
 * - 1 <= nums[i] <= 10^5
 */
public class Solution1390_FourDivisors_Approach2 {

    public int sumFourDivisors(int[] nums) {
        // C is the upper bound of the array nums, and C3 is the cube root of C.
        int C = 100000;
        int C3 = 46;

        boolean[] isPrime = new boolean[C + 1];
        Arrays.fill(isPrime, true);
        List<Integer> primes = new ArrayList<Integer>();

        // Sieve of Eratosthenes
        for (int i = 2; i <= C; ++i) {
            if (isPrime[i]) {
                primes.add(i);
            }
            for (int j = i + i; j <= C; j += i) {
                isPrime[j] = false;
            }
        }

        // Sieve of Euler
        /*
        for (int i = 2; i <= C; ++i) {
            if (isPrime[i]) {
                primes.add(i);
            }
            for (int prime : primes) {
                if (i * prime > C) {
                    break;
                }
                isPrime[i * prime] = false;
                if (i % prime == 0) {
                    break;
                }
            }
        }
        */

        // Construct all four factors using the prime table
        Map<Integer, Integer> factor4 = new HashMap<Integer, Integer>();
        for (int prime : primes) {
            if (prime <= C3) {
                factor4.put(
                    prime * prime * prime,
                    1 + prime + prime * prime + prime * prime * prime
                );
            }
        }
        for (int i = 0; i < primes.size(); ++i) {
            for (int j = i + 1; j < primes.size(); ++j) {
                if (primes.get(i) <= C / primes.get(j)) {
                    factor4.put(
                        primes.get(i) * primes.get(j),
                        1 +
                        primes.get(i) +
                        primes.get(j) +
                        primes.get(i) * primes.get(j)
                    );
                } else {
                    break;
                }
            }
        }

        int ans = 0;
        for (int num : nums) {
            if (factor4.containsKey(num)) {
                ans += factor4.get(num);
            }
        }
        return ans;
    }
}
