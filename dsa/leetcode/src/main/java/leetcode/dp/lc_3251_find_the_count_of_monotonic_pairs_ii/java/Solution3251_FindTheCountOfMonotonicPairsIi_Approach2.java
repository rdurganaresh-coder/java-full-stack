package leetcode.dp.lc_3251_find_the_count_of_monotonic_pairs_ii.java;

// Problem: Find the Count of Monotonic Pairs II
// Approach 2/2: [JAVA] 2ms Beats 100 % | Fastest Solution | Combinatorics
// Source: https://leetcode.com/problems/find-the-count-of-monotonic-pairs-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3251 - Find the Count of Monotonic Pairs II (Hard)
 *
 * You are given an array of positive integers nums of length n.
 *
 * We call a pair of non-negative integer arrays (arr1, arr2) monotonic if:
 *
 * - The lengths of both arrays are n.
 *
 * - arr1 is monotonically non-decreasing, in other words, arr1[0] <= arr1[1] <= ... <= arr1[n - 1].
 *
 * - arr2 is monotonically non-increasing, in other words, arr2[0] >= arr2[1] >= ... >= arr2[n - 1].
 *
 * - arr1[i] + arr2[i] == nums[i] for all 0 <= i <= n - 1.
 *
 * Return the count of monotonic pairs.
 *
 * Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: nums = [2,3,2]
 *
 * Output: 4
 *
 * Explanation:
 *
 * The good pairs are:
 *
 * - ([0, 1, 1], [2, 2, 1])
 *
 * - ([0, 1, 2], [2, 2, 0])
 *
 * - ([0, 2, 2], [2, 1, 0])
 *
 * - ([1, 2, 2], [1, 1, 0])
 *
 * Example 2:
 *
 * Input: nums = [5,5,5,5]
 *
 * Output: 126
 *
 * Constraints:
 *
 * - 1 <= n == nums.length <= 2000
 *
 * - 1 <= nums[i] <= 1000
 */
public class Solution3251_FindTheCountOfMonotonicPairsIi_Approach2 {

    int MOD = 1_000_000_007;

    int countOfPairs(int[] nums) {

        /*
            Problem Statement:
            -----------------
            We are given an array nums.

            We need to construct two arrays:
                    arr1 and arr2

            such that:

                1. arr1[i] + arr2[i] = nums[i]
                2. arr1 is non-decreasing.
                3. arr2 is non-increasing.

            We must count the total number of valid pairs (arr1, arr2).

            ---------------------------------------------------------------

            Initial Thoughts (Dynamic Programming):
            ---------------------------------------
            A natural DP formulation is:

                    dp[i][x]

            where x represents arr1[i].

            Since arr2[i] = nums[i] - arr1[i], every state is completely
            determined by arr1.

            Transition:

                Suppose

                    arr1[i] = x
                    arr1[i-1] = y

                Then the constraints become

                    x >= y

                and

                    nums[i] - x <= nums[i-1] - y

                Rearranging,

                    y <= nums[i-1] - nums[i] + x

                Therefore,

                    y <= min(x,
                             nums[i-1] - nums[i] + x)

                Hence every transition becomes

                    dp[i][x]
                    =
                    Σ dp[i-1][y]

                    where
                    y <= min(x,
                             nums[i-1] - nums[i] + x)

            This DP can be optimized using prefix sums, resulting in an
            O(n * MAX) solution.

            ---------------------------------------------------------------

            Key Observation:
            ----------------

            Although the DP is already efficient, something much deeper is
            happening.

            Let

                    diff = nums[i] - nums[i-1]

            If diff <= 0,

            then the only restriction is

                    arr1[i] >= arr1[i-1]

            No additional increase is forced.

            ---------------------------------------------------------------

            However,

            if diff > 0,

            then

                    arr2[i]
                    =
                    nums[i] - arr1[i]

            must still remain non-increasing.

            Therefore,

                    arr1[i]
                    >=
                    arr1[i-1] + diff

            This means whenever nums increases,

            arr1 is FORCED to increase by at least that much.

            ---------------------------------------------------------------

            Mandatory Increase:
            -------------------

            Let

                    mandatoryIncrease
                    =
                    Σ max(0, nums[i] - nums[i-1])

            This quantity represents the minimum total increase that arr1
            must perform in order to satisfy all constraints.

            If the last value of nums is

                    nums[n-1]

            then the maximum possible value of arr1[n-1] is also nums[n-1]
            (because arr2 cannot become negative).

            Therefore,

                    mandatoryIncrease
                    <=
                    arr1[n-1]
                    <=
                    nums[n-1]

            Define

                    v
                    =
                    nums[n-1]
                    -
                    mandatoryIncrease

            Here,

                    mandatoryIncrease

            is the increase that MUST happen,

            while

                    v

            is the remaining increase that may be distributed freely.

            ---------------------------------------------------------------

            Impossible Case:
            ----------------

            If

                    v < 0

            then

                    mandatoryIncrease
                    >
                    nums[n-1]

            which is impossible.

            Hence,

                    answer = 0.

            ---------------------------------------------------------------

            Final Observation (Stars and Bars):
            -----------------------------------

            After satisfying every mandatory increase,

            we have

                    v

            extra increments remaining.

            These increments may be inserted

                • before the first element,
                • between any two consecutive elements,
                • after the last element.

            There are

                    n + 1

            possible positions.

            Thus we are simply distributing

                    v

            identical objects into

                    n + 1

            boxes.

            By the classical Stars and Bars theorem,

            the number of ways equals

                    C(v + n, v)

            Therefore,

                    Answer
                    =
                    C(n + v, v)

            ---------------------------------------------------------------

            Computing the Combination:
            --------------------------

            Since

                    MOD = 1e9 + 7

            is prime,

            we compute

                    C(N, R)

            as

                    N!
                    -------------------
                    R!(N-R)!

            modulo MOD.

            Division under modulo is performed using Fermat's Little Theorem:

                    a^(MOD-2)
                    ≡
                    a^(-1) (mod MOD)

            Thus,

                    denominatorInverse
                    =
                    (R!(N-R)!)^(MOD-2)

            which is computed efficiently using Binary Exponentiation.

            ---------------------------------------------------------------

            Complexity Analysis:
            --------------------

            Calculating mandatory increase:
                    O(n)

            Computing factorials:
                    O(n + v)

            Binary exponentiation:
                    O(log MOD)

            Overall Time Complexity:
                    O(n + v + log MOD)

            Space Complexity:
                    O(n + v)
        */

        int n = nums.length ;

        long increase = 0 ;

        for(int i = 1 ; i < n ; i ++)
        {
            increase += Math.max(0, nums[i] - nums[i - 1]) ;
        }

        long v = nums[n - 1] - increase ;

        if(v < 0) return 0 ;

        return (int)comb(n + (int)v, (int)v) ;
    }

    long comb(int N, int R)
    {
        if(R < 0 || R > N) return 0 ;

        long[] fact = new long[N + 1] ;
        fact[0] = 1 ;

        for(int i = 1 ; i <= N ; i ++)
        {
            fact[i] = fact[i - 1] * i % MOD ;
        }

        long den = fact[R] * fact[N - R] % MOD ;

        return fact[N] * modPow(den, MOD - 2) % MOD ;
    }

    long modPow(long a, long e)
    {
        long res = 1 ;

        while(e > 0)
        {
            if((e & 1) == 1)
            {
                res = res * a % MOD ;
            }

            a = a * a % MOD ;
            e >>= 1 ;
        }

        return res ;
    }
}
