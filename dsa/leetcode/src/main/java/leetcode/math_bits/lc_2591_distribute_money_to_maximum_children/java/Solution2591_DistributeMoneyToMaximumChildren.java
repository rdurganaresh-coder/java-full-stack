package leetcode.math_bits.lc_2591_distribute_money_to_maximum_children.java;

// Problem: Distribute Money to Maximum Children
// Approach 1/1: Easy Solution | All Edge Cases Explained with Examples
// Source: https://leetcode.com/problems/distribute-money-to-maximum-children/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2591 - Distribute Money to Maximum Children (Easy)
 *
 * You are given an integer money denoting the amount of money (in dollars) that you have and another
 * integer children denoting the number of children that you must distribute the money to.
 *
 * You have to distribute the money according to the following rules:
 *
 * - All money must be distributed.
 *
 * - Everyone must receive at least 1 dollar.
 *
 * - Nobody receives 4 dollars.
 *
 * Return the maximum number of children who may receive exactly 8 dollars if you distribute the money
 * according to the aforementioned rules. If there is no way to distribute the money, return -1.
 *
 * Example 1:
 *
 * Input: money = 20, children = 3
 * Output: 1
 * Explanation:
 * The maximum number of children with 8 dollars will be 1. One of the ways to distribute the money is:
 * - 8 dollars to the first child.
 * - 9 dollars to the second child.
 * - 3 dollars to the third child.
 * It can be proven that no distribution exists such that number of children getting 8 dollars is greater than 1.
 *
 * Example 2:
 *
 * Input: money = 16, children = 2
 * Output: 2
 * Explanation: Each child can be given 8 dollars.
 *
 * Constraints:
 *
 * - 1 <= money <= 200
 *
 * - 2 <= children <= 30
 */
public class Solution2591_DistributeMoneyToMaximumChildren {
    public int distMoney(int money, int children) {
        // every child gets 1 dollar
        int moneyLeft = money - children; 

        // if money cannot be distributed to all children
        if(moneyLeft < 0) 
            return -1; 

        // if all children can get 8 dollars
        if(moneyLeft / 7 == children && moneyLeft % 7 == 0) 
            return children;

        // if a child can get 4 dollars 
        if(moneyLeft / 7 == children - 1 && moneyLeft % 7 == 3)
            return children - 2;
        
        // if not every child gets 8 dollars and nobody gets 4 dollars
        int count = (children - 1) < (moneyLeft / 7) ? (children - 1) : (moneyLeft / 7);
        return count;
    }
}
