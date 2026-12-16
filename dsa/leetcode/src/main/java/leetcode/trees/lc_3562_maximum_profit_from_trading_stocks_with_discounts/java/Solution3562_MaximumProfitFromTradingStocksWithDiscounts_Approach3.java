package leetcode.trees.lc_3562_maximum_profit_from_trading_stocks_with_discounts.java;

// Problem: Maximum Profit from Trading Stocks with Discounts
// Approach 3/3: Detailed Editorial | Tree DP | DFS | C++ | Python | Java
// Source: https://leetcode.com/problems/maximum-profit-from-trading-stocks-with-discounts/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3562 - Maximum Profit from Trading Stocks with Discounts (Hard)
 *
 * You are given an integer n, representing the number of employees in a company. Each employee is assigned
 * a unique ID from 1 to n, and employee 1 is the CEO, is the direct or indirect boss of every employee. You
 * are given two 1-based integer arrays, present and future, each of length n, where:
 *
 * - present[i] represents the current price at which the i^th employee can buy a stock today.
 *
 * - future[i] represents the expected price at which the i^th employee can sell the stock tomorrow.
 *
 * The company's hierarchy is represented by a 2D integer array hierarchy, where hierarchy[i] = [u_i, v_i]
 * means that employee u_i is the direct boss of employee v_i.
 *
 * Additionally, you have an integer budget representing the total funds available for investment.
 *
 * However, the company has a discount policy: if an employee's direct boss purchases their own stock, then
 * the employee can buy their stock at half the original price (floor(present[v] / 2)).
 *
 * Return the maximum profit that can be achieved without exceeding the given budget.
 *
 * Note:
 *
 * - You may buy each stock at most once.
 *
 * - You cannot use any profit earned from future stock prices to fund additional investments and must buy
 * only from budget.
 *
 * Example 1:
 *
 * Input: n = 2, present = [1,2], future = [4,3], hierarchy = [[1,2]], budget = 3
 *
 * Output: 5
 *
 * Explanation:
 *
 * - Employee 1 buys the stock at price 1 and earns a profit of 4 - 1 = 3.
 *
 * - Since Employee 1 is the direct boss of Employee 2, Employee 2 gets a discounted price of floor(2 / 2) = 1.
 *
 * - Employee 2 buys the stock at price 1 and earns a profit of 3 - 1 = 2.
 *
 * - The total buying cost is 1 + 1 = 2 <= budget. Thus, the maximum total profit achieved is 3 + 2 = 5.
 *
 * Example 2:
 *
 * Input: n = 2, present = [3,4], future = [5,8], hierarchy = [[1,2]], budget = 4
 *
 * Output: 4
 *
 * Explanation:
 *
 * - Employee 2 buys the stock at price 4 and earns a profit of 8 - 4 = 4.
 *
 * - Since both employees cannot buy together, the maximum profit is 4.
 *
 * Example 3:
 *
 * Input: n = 3, present = [4,6,8], future = [7,9,11], hierarchy = [[1,2],[1,3]], budget = 10
 *
 * Output: 10
 *
 * Explanation:
 *
 * - Employee 1 buys the stock at price 4 and earns a profit of 7 - 4 = 3.
 *
 * - Employee 3 would get a discounted price of floor(8 / 2) = 4 and earns a profit of 11 - 4 = 7.
 *
 * - Employee 1 and Employee 3 buy their stocks at a total cost of 4 + 4 = 8 <= budget. Thus, the maximum
 * total profit achieved is 3 + 7 = 10.
 *
 * Example 4:
 *
 * Input: n = 3, present = [5,2,3], future = [8,5,6], hierarchy = [[1,2],[2,3]], budget = 7
 *
 * Output: 12
 *
 * Explanation:
 *
 * - Employee 1 buys the stock at price 5 and earns a profit of 8 - 5 = 3.
 *
 * - Employee 2 would get a discounted price of floor(2 / 2) = 1 and earns a profit of 5 - 1 = 4.
 *
 * - Employee 3 would get a discounted price of floor(3 / 2) = 1 and earns a profit of 6 - 1 = 5.
 *
 * - The total cost becomes 5 + 1 + 1 = 7 <= budget. Thus, the maximum total profit achieved is 3 + 4 + 5 = 12.
 *
 * Constraints:
 *
 * - 1 <= n <= 160
 *
 * - present.length, future.length == n
 *
 * - 1 <= present[i], future[i] <= 50
 *
 * - hierarchy.length == n - 1
 *
 * - hierarchy[i] == [u_i, v_i]
 *
 * - 1 <= u_i, v_i <= n
 *
 * - u_i != v_i
 *
 * - 1 <= budget <= 160
 *
 * - There are no duplicate edges.
 *
 * - Employee 1 is the direct or indirect boss of every employee.
 *
 * - The input graph hierarchy is guaranteed to have no cycles.
 */
public class Solution3562_MaximumProfitFromTradingStocksWithDiscounts_Approach3 {

    public int maxProfit(int n, int[] present, int[] future, int[][] hierarchy, int budget) {
        // Build tree
        List<Integer>[] tree = new List[n];
        for (int i = 0; i < n; i++) tree[i] = new ArrayList<>();
        for (int[] edge : hierarchy) {
            tree[edge[0] - 1].add(edge[1] - 1);
        }

        int[][][] dp = new int[n][2][budget + 1];  // [node][parentBought][budget]
        dfs(0, present, future, tree, dp, budget);

        // Answer is the max profit in dp[0][0][b] for any b <= budget
        int ans = 0;
        for (int b = 0; b <= budget; b++) {
            ans = Math.max(ans, dp[0][0][b]);
        }
        return ans;
    }

    private void dfs(int u, int[] present, int[] future, List<Integer>[] tree,
                            int[][][] dp, int budget) {
        // Base case: no children, init to 0
        for (int b = 0; b <= budget; b++) dp[u][0][b] = dp[u][1][b] = 0;

        // For each child, process recursively
        List<int[][]> childDPs = new ArrayList<>();
        for (int v : tree[u]) {
            dfs(v, present, future, tree, dp, budget);
            childDPs.add(new int[][]{dp[v][0], dp[v][1]});
        }

        // For parentNotBought and parentBought
        for (int parentBought = 0; parentBought <= 1; parentBought++) {
            int price = parentBought == 1 ? present[u] / 2 : present[u];
            int profit = future[u] - price;

            // Create DP array to fill for this u
            int[] curr = new int[budget + 1];

            // Option 1: don't buy u
            int[] base = new int[budget + 1];
            base[0] = 0;
            for (int[][] child : childDPs) {
                int[] next = new int[budget + 1];
                for (int b1 = 0; b1 <= budget; b1++) {
                    for (int b2 = 0; b1 + b2 <= budget; b2++) {
                        next[b1 + b2] = Math.max(next[b1 + b2], base[b1] + child[0][b2]);
                    }
                }
                base = next;
            }

            for (int b = 0; b <= budget; b++) {
                curr[b] = Math.max(curr[b], base[b]); // not buying u
            }

            // Option 2: buy u
            if (price <= budget) {
                int[] baseBuy = new int[budget + 1];
                baseBuy[0] = 0;
                for (int[][] child : childDPs) {
                    int[] next = new int[budget + 1];
                    for (int b1 = 0; b1 <= budget; b1++) {
                        for (int b2 = 0; b1 + b2 <= budget; b2++) {
                            next[b1 + b2] = Math.max(next[b1 + b2], baseBuy[b1] + child[1][b2]);
                        }
                    }
                    baseBuy = next;
                }

                for (int b = price; b <= budget; b++) {
                    curr[b] = Math.max(curr[b], baseBuy[b - price] + profit);
                }
            }

            dp[u][parentBought] = curr;
        }
    }
}
