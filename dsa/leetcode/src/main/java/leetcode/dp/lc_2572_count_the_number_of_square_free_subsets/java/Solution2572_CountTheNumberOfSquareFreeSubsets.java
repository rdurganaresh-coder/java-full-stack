package leetcode.dp.lc_2572_count_the_number_of_square_free_subsets.java;

// Problem: Count the Number of Square-Free Subsets
// Approach 1/1: Easy Java Solution
// Source: https://leetcode.com/problems/count-the-number-of-square-free-subsets/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2572 - Count the Number of Square-Free Subsets (Medium)
 *
 * You are given a positive integer 0-indexed array nums.
 *
 * A subset of the array nums is square-free if the product of its elements is a square-free integer.
 *
 * A square-free integer is an integer that is divisible by no square number other than 1.
 *
 * Return the number of square-free non-empty subsets of the array nums. Since the answer may be too large,
 * return it modulo 10^9 + 7.
 *
 * A non-empty subset of nums is an array that can be obtained by deleting some (possibly none but not all)
 * elements from nums. Two subsets are different if and only if the chosen indices to delete are different.
 *
 * Example 1:
 *
 * Input: nums = [3,4,4,5]
 * Output: 3
 * Explanation: There are 3 square-free subsets in this example:
 * - The subset consisting of the 0^th element [3]. The product of its elements is 3, which is a square-free
 * integer.
 * - The subset consisting of the 3^rd element [5]. The product of its elements is 5, which is a square-free
 * integer.
 * - The subset consisting of 0^th and 3^rd elements [3,5]. The product of its elements is 15, which is a
 * square-free integer.
 * It can be proven that there are no more than 3 square-free subsets in the given array.
 *
 * Example 2:
 *
 * Input: nums = [1]
 * Output: 1
 * Explanation: There is 1 square-free subset in this example:
 * - The subset consisting of the 0^th element [1]. The product of its elements is 1, which is a square-free
 * integer.
 * It can be proven that there is no more than 1 square-free subset in the given array.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - 1 <= nums[i] <= 30
 */
public class Solution2572_CountTheNumberOfSquareFreeSubsets {
    List<Integer> prime = new ArrayList<>();
    int n;
    int[][] primes;
    int mod = 1_000_000_007;
    Long dp[][];
    boolean isPrime(int val) {
        if (val < 2) return false;
        for (int i = 2; i * i <= val; i++) {
            if (val % i == 0) return false;
        }
        return true;
    }

    void setprime(int val, int[] arr) {
        for (int i = 0; i < n; i++) {
            int c = 0;
            int v = val;
            while (v % prime.get(i) == 0) {
                c++;
                v /= prime.get(i);
            }
            arr[i] = c;
        }
    }

    long helper(List<Integer> pos, int idx, int mask) {
        if (idx == pos.size()) return 1;
        if(dp[mask][idx]!=null) return dp[mask][idx];
        long res = helper(pos, idx + 1, mask) % mod;
        
        int val = pos.get(idx);
        int newMask = mask;
        boolean ok = true;

        for (int i = 0; i < n; i++) {
            if (primes[val][i] == 1) {
                if ((mask & (1 << i)) != 0) {
                    ok = false;
                    break;
                }
                newMask |= (1 << i);
            }
        }

        if (ok) {
            res = (res + helper(pos, idx + 1, newMask)) % mod;
        }

        return dp[mask][idx]=res;
    }

    public int squareFreeSubsets(int[] nums) {
       
        for (int i = 2; i <= 30; i++) {
            if (isPrime(i)) prime.add(i);
        }

        n = prime.size();
        primes = new int[31][n];

        for (int i = 2; i <= 30; i++) {
            setprime(i, primes[i]);
        }

    
        List<Integer> pos = new ArrayList<>();
        for (int x : nums) {
            boolean ok = true;
            for (int i = 0; i < n; i++) {
                if (primes[x][i] > 1) {
                    ok = false;
                    break;
                }
            }
            if (ok) pos.add(x);
        }
        dp=new Long[1<<n][pos.size()];
        long ans = helper(pos, 0, 0) - 1; 
        return (int)((ans + mod) % mod);
    }
}
