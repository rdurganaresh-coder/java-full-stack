package leetcode.dp.lc_0279_perfect_squares.java;

// Problem: Perfect Squares
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/perfect-squares/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #279 - Perfect Squares (Medium)
 *
 * Given an integer n, return the least number of perfect square numbers that sum to n.
 *
 * A perfect square is an integer that is the square of an integer; in other words, it is the product of
 * some integer with itself. For example, 1, 4, 9, and 16 are perfect squares while 3 and 11 are not.
 *
 * Example 1:
 *
 * Input: n = 12
 * Output: 3
 * Explanation: 12 = 4 + 4 + 4.
 *
 * Example 2:
 *
 * Input: n = 13
 * Output: 2
 * Explanation: 13 = 4 + 9.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^4
 */
public class Solution0279_PerfectSquares {
    public int numSquares(int n) {
        int[] dp = new int[n+1];
        Arrays.fill(dp, n);
        dp[0] = 0;

        for(int target = 0; target < n + 1; target++){
            for(int s = 0; s < target; s++){
                int square = s*s;
                if(target - square < 0)
                    break;
                dp[target] = Math.min(dp[target], 1 + dp[target - square]);    
            }
        }
        return dp[n];
    }
}

/*---------------------------------------------------------------------------------------------------------------------------------------------------------*/

//This is a BFS based approach.
//We can also do this problem similar to coin change but the Time and space complexity will remain same (Just an extra queue in this one stil linear space).

class Solution {

    public int numSquares(int n) {
        Queue<Integer> q = new LinkedList<>();
        //add visited array so we don't go to values which we have traversed already (similar to dp) otherwise this will give tle
        HashSet<Integer> visited = new HashSet<>();
        int ans = 0;
        q.offer(n);
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int cur = q.poll();
                if (cur == 0) return ans;
                for (int j = 1; j <= cur / j; j++) {
                    if (!visited.contains(cur - j * j)) {
                        q.offer(cur - j * j);
                        visited.add(cur - j * j);
                    }
                }
            }
            ans++;
        }
        return -1;
    }
}
