package leetcode.dp.lc_3592_inverse_coin_change.java;

// Problem: Inverse Coin Change
// Approach 1/3: [Understanding Guaranteed] Greedy: Step by Step Solution Guide | Python | Java | C++
// Source: https://leetcode.com/problems/inverse-coin-change/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3592 - Inverse Coin Change (Medium)
 *
 * You are given a 1-indexed integer array numWays, where numWays[i] represents the number of ways to select
 * a total amount i using an infinite supply of some fixed coin denominations. Each denomination is a
 * positive integer with value at most numWays.length.
 *
 * However, the exact coin denominations have been lost. Your task is to recover the set of denominations
 * that could have resulted in the given numWays array.
 *
 * Return a sorted array containing unique integers which represents this set of denominations.
 *
 * If no such set exists, return an empty array.
 *
 * Example 1:
 *
 * Input: numWays = [0,1,0,2,0,3,0,4,0,5]
 *
 * Output: [2,4,6]
 *
 * Explanation:
 *
 * Amount |
 * Number of ways |
 * Explanation |
 *
 * 1 |
 * 0 |
 * There is no way to select coins with total value 1. |
 *
 * 2 |
 * 1 |
 * The only way is [2]. |
 *
 * 3 |
 * 0 |
 * There is no way to select coins with total value 3. |
 *
 * 4 |
 * 2 |
 * The ways are [2, 2] and [4]. |
 *
 * 5 |
 * 0 |
 * There is no way to select coins with total value 5. |
 *
 * 6 |
 * 3 |
 * The ways are [2, 2, 2], [2, 4], and [6]. |
 *
 * 7 |
 * 0 |
 * There is no way to select coins with total value 7. |
 *
 * 8 |
 * 4 |
 * The ways are [2, 2, 2, 2], [2, 2, 4], [2, 6], and [4, 4]. |
 *
 * 9 |
 * 0 |
 * There is no way to select coins with total value 9. |
 *
 * 10 |
 * 5 |
 * The ways are [2, 2, 2, 2, 2], [2, 2, 2, 4], [2, 4, 4], [2, 2, 6], and [4, 6]. |
 *
 * Example 2:
 *
 * Input: numWays = [1,2,2,3,4]
 *
 * Output: [1,2,5]
 *
 * Explanation:
 *
 * Amount |
 * Number of ways |
 * Explanation |
 *
 * 1 |
 * 1 |
 * The only way is [1]. |
 *
 * 2 |
 * 2 |
 * The ways are [1, 1] and [2]. |
 *
 * 3 |
 * 2 |
 * The ways are [1, 1, 1] and [1, 2]. |
 *
 * 4 |
 * 3 |
 * The ways are [1, 1, 1, 1], [1, 1, 2], and [2, 2]. |
 *
 * 5 |
 * 4 |
 * The ways are [1, 1, 1, 1, 1], [1, 1, 1, 2], [1, 2, 2], and [5]. |
 *
 * Example 3:
 *
 * Input: numWays = [1,2,3,4,15]
 *
 * Output: []
 *
 * Explanation:
 *
 * No set of denomination satisfies this array.
 *
 * Constraints:
 *
 * - 1 <= numWays.length <= 100
 *
 * - 0 <= numWays[i] <= 2 * 10^8
 */
public class Solution3592_InverseCoinChange_Approach1 {
    public List<Integer> findCoins(int[] numWays) {
        int n = numWays.length;
        long[] myWays = new long[n + 1];
        myWays[0] = 1;
    
        List<Integer> res = new ArrayList<>();
    
        for (int i = 1; i <= n; i++) {
            // If `myWays[x] == numWays[x]`, move on.
            if (myWays[i] == numWays[i - 1]) continue;
    
            // If `myWays[x] + 1 == numWays[x]` → add that value as a coin in our basket and update `myWays`, so `myWays[x...n]` accounts for ways with the new coin.
            if (numWays[i - 1] - myWays[i] == 1) {
                res.add(i);
                for (int j = i; j <= n; j++) {
                    myWays[j] += myWays[j - i];
                }
    
            // If `myWays[x] + 1 < numWays[x]` → no solution. (*see below for why)
            } else {
                return Collections.emptyList();
            }
        }
        return res;
    }
}
