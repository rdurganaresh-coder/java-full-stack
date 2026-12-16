package leetcode.arrays.lc_2412_minimum_money_required_before_transactions.java;

// Problem: Minimum Money Required Before Transactions
// Approach 2/2: Easiest Way to Solve!!!!!!
// Source: https://leetcode.com/problems/minimum-money-required-before-transactions/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2412 - Minimum Money Required Before Transactions (Hard)
 *
 * You are given a 0-indexed 2D integer array transactions, where transactions[i] = [cost_i, cashback_i].
 *
 * The array describes transactions, where each transaction must be completed exactly once in some order. At
 * any given moment, you have a certain amount of money. In order to complete transaction i, money >= cost_i
 * must hold true. After performing a transaction, money becomes money - cost_i + cashback_i.
 *
 * Return the minimum amount of money required before any transaction so that all of the transactions can be
 * completed regardless of the order of the transactions.
 *
 * Example 1:
 *
 * Input: transactions = [[2,1],[5,0],[4,2]]
 * Output: 10
 * Explanation:
 * Starting with money = 10, the transactions can be performed in any order.
 * It can be shown that starting with money < 10 will fail to complete all transactions in some order.
 *
 * Example 2:
 *
 * Input: transactions = [[3,0],[0,3]]
 * Output: 3
 * Explanation:
 * - If transactions are in the order [[3,0],[0,3]], the minimum money required to complete the transactions
 * is 3.
 * - If transactions are in the order [[0,3],[3,0]], the minimum money required to complete the transactions
 * is 0.
 * Thus, starting with money = 3, the transactions can be performed in any order.
 *
 * Constraints:
 *
 * - 1 <= transactions.length <= 10^5
 *
 * - transactions[i].length == 2
 *
 * - 0 <= cost_i, cashback_i <= 10^9
 */
public class Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2 {
    public long minimumMoney(int[][] transactions) { 
        int n=transactions.length; 
        long l = 0, max = 0;
        for (int i = 0; i < n; i++) { 
            if (transactions[i][0] > transactions[i][1]) {
                l += (transactions[i][0] - transactions[i][1]);
            }
        }

        for (int i = 0; i < n; i++) { 
            int cost = transactions[i][0]; 
            int cashback = transactions[i][1]; 

            if (cost > cashback) {
                max = Math.max(max, l - (cost - cashback) + cost);
            } else {
                max = Math.max(max, l + cost);
            }
        }
           return max;
        }
}
