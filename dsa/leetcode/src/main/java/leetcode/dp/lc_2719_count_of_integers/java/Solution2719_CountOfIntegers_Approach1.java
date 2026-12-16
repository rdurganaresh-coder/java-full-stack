package leetcode.dp.lc_2719_count_of_integers.java;

// Problem: Count of Integers
// Approach 1/2: Recursion + DP || Simple Solution || Easy to Understand
// Source: https://leetcode.com/problems/count-of-integers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2719 - Count of Integers (Hard)
 *
 * You are given two numeric strings num1 and num2 and two integers max_sum and min_sum. We denote an
 * integer x to be good if:
 *
 * - num1 <= x <= num2
 *
 * - min_sum <= digit_sum(x) <= max_sum.
 *
 * Return the number of good integers. Since the answer may be large, return it modulo 10^9 + 7.
 *
 * Note that digit_sum(x) denotes the sum of the digits of x.
 *
 * Example 1:
 *
 * Input: num1 = "1", num2 = "12", min_sum = 1, max_sum = 8
 * Output: 11
 * Explanation: There are 11 integers whose sum of digits lies between 1 and 8 are 1,2,3,4,5,6,7,8,10,11,
 * and 12. Thus, we return 11.
 *
 * Example 2:
 *
 * Input: num1 = "1", num2 = "5", min_sum = 1, max_sum = 5
 * Output: 5
 * Explanation: The 5 integers whose sum of digits lies between 1 and 5 are 1,2,3,4, and 5. Thus, we return 5.
 *
 * Constraints:
 *
 * - 1 <= num1 <= num2 <= 10^22
 *
 * - 1 <= min_sum <= max_sum <= 400
 */
public class Solution2719_CountOfIntegers_Approach1 {
    long[][][] dp;
    int n;
    String s;
    int max;
    int min;
    int mod = 1000000007;

    public long func(int ind, int tight, int sum) {
        if(ind == s.length()) {
            if(sum <= max) return 1;
            return 0;
        }

        if(dp[ind][tight][sum] != -1) return dp[ind][tight][sum];

        int lim = ((tight == 1) ? (s.charAt(ind)-'0') : 9);
        long ans = 0;

        for(int i=0; i<=lim; i++) {
            int ntight = ((tight == 1) && i == lim) ? 1 : 0;
            ans = (ans + func(ind+1, ntight, sum+i)) % mod;
        }

        return dp[ind][tight][sum] = ans;
    }


String minusOne(String s) {
    StringBuilder sb = new StringBuilder(s);
    int i = sb.length() - 1;

    while(i >= 0 && sb.charAt(i) == '0') {
        sb.setCharAt(i, '9');
        i--;
    }

    if(i >= 0) {
        sb.setCharAt(i, (char)(sb.charAt(i) - 1));
    }

    // remove leading zeros
    while(sb.length() > 1 && sb.charAt(0) == '0') {
        sb.deleteCharAt(0);
    }

    return sb.toString();
}

    public int count(String num1, String num2, int min_sum, int max_sum) {
        s = num2;
        n = s.length();

        dp = new long[n][2][401];
        for(long[][] a : dp)
            for(long[] b : a)
                Arrays.fill(b, -1L);

        max = max_sum;
        long ans1 = func(0, 1, 0);

        for(long[][] a : dp)
            for(long[] b : a)
                Arrays.fill(b, -1L);

        max = min_sum - 1;
        ans1 = (ans1 - func(0 ,1, 0) + mod) % mod;

        s = minusOne(num1);
        n = s.length();

        for(long[][] a : dp)
            for(long[] b : a)
                Arrays.fill(b, -1L);

        max = max_sum;
        long ans2 = func(0, 1, 0);

       for(long[][] a : dp)
            for(long[] b : a)
                Arrays.fill(b, -1L);

        max = min_sum - 1;
        ans2 = (ans2 - func(0 ,1, 0) + mod) % mod;

        return (int)(ans1 - ans2  + mod) % mod;
    }
}
