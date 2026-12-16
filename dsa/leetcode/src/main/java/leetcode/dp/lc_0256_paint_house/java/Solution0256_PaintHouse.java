package leetcode.dp.lc_0256_paint_house.java;

// Problem: Paint House
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/paint-house/

import java.util.*;

public class Solution0256_PaintHouse {
    public int minCost(int[][] costs) {
        int[] dp = new int[3];
        for (int i = 0; i < costs.length; i++) {
            int dp0 = costs[i][0] + Math.min(dp[1], dp[2]);
            int dp1 = costs[i][1] + Math.min(dp[0], dp[2]);
            int dp2 = costs[i][2] + Math.min(dp[0], dp[1]);
            dp = new int[] { dp0, dp1, dp2 };
        }
        return Arrays.stream(dp).min().getAsInt();
    }
}
