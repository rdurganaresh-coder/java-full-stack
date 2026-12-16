package leetcode.dp.lc_1735_count_ways_to_make_array_with_product.java;

// Problem: Count Ways to Make Array With Product
// Approach 1/2: Combinatorics solution (precomputed factorials and prime factors)
// Source: https://leetcode.com/problems/count-ways-to-make-array-with-product/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1735 - Count Ways to Make Array With Product (Hard)
 *
 * You are given a 2D integer array, queries. For each queries[i], where queries[i] = [n_i, k_i], find the
 * number of different ways you can place positive integers into an array of size n_i such that the product
 * of the integers is k_i. As the number of ways may be too large, the answer to the i^th query is the
 * number of ways modulo 10^9 + 7.
 *
 * Return an integer array answer where answer.length == queries.length, and answer[i] is the answer to the
 * i^th query.
 *
 * Example 1:
 *
 * Input: queries = [[2,6],[5,1],[73,660]]
 * Output: [4,1,50734910]
 * Explanation: Each query is independent.
 * [2,6]: There are 4 ways to fill an array of size 2 that multiply to 6: [1,6], [2,3], [3,2], [6,1].
 * [5,1]: There is 1 way to fill an array of size 5 that multiply to 1: [1,1,1,1,1].
 * [73,660]: There are 1050734917 ways to fill an array of size 73 that multiply to 660. 1050734917 modulo
 * 10^9 + 7 = 50734910.
 *
 * Example 2:
 *
 * Input: queries = [[1,1],[2,2],[3,3],[4,4],[5,5]]
 * Output: [1,2,3,10,5]
 *
 * Constraints:
 *
 * - 1 <= queries.length <= 10^4
 *
 * - 1 <= n_i, k_i <= 10^4
 */
public class Solution1735_CountWaysToMakeArrayWithProduct_Approach1 {
    private static final int MOD = 1_000_000_007;
    private static final int MAX = 10020;

    private int[] spf;
    private long[] fact;
    private long[] invFact;

    public int[] waysToFillArray(int[][] queries) {
        int q = queries.length;
        int[] answer = new int[q];

        buildSieve();
        buildFactorials();

        for (int i = 0; i < q; i++)
            answer[i] = countWays(queries[i][0], queries[i][1]);

        return answer;
    }

    private int countWays(int n, int x) {
        long ways = 1L;

        while (x > 1) {
            int p = spf[x];
            int e = 0;

            while (x % p == 0) {
                x /= p;
                e++;
            }

            // product of all C(n + e - 1, e)
            ways = (ways) * C(n + e - 1, e) % MOD;
        }

        return (int) ways;
    }

    // precompute smallest prime factor of each number
    private void buildSieve() {
        spf = new int[MAX];

        for (int i = 2; i < MAX; i++)
            spf[i] = i;

        for (int i = 1; i * i < MAX; i++)
            if (spf[i] == i)
                for (int j = i * i; j < MAX; j += i)
                    if (spf[j] == j)
                        spf[j] = i;
    }

    // precompute factorials
    private void buildFactorials() {
        fact = new long[MAX];
        fact[0] = 1;

        for (int i = 1; i < MAX; i++)
            fact[i] = (i * fact[i - 1]) % MOD;

        invFact = new long[MAX];
        invFact[MAX - 1] = modPow(fact[MAX - 1], MOD - 2);

        for (int i = MAX - 2; i >= 0; i--)
            invFact[i] = (invFact[i + 1] * (i + 1)) % MOD;
    }

    // nCr
    private long C(int n, int r) {
        return fact[n] * invFact[n - r] % MOD * invFact[r] % MOD;
    }

    // binary exponentiation; used only once
    private long modPow(long a, int b) {
        long res = 1;

        while (b > 0) {
            if ((b & 1) == 1)
                res = (res * a) % MOD;

            a = (a * a) % MOD;
            b >>= 1;
        }

        return res;
    }
}
