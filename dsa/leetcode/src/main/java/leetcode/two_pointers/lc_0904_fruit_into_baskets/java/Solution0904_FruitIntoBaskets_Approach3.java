package leetcode.two_pointers.lc_0904_fruit_into_baskets.java;

// Problem: Fruit Into Baskets
// Approach 3/3: 🔥SIMPLE 💯 % 🎯✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART
// Source: https://leetcode.com/problems/fruit-into-baskets/

import java.util.*;

import java.util.HashMap;

/**
 * [PROBLEM STATEMENT]
 * #904 - Fruit Into Baskets (Medium)
 *
 * You are visiting a farm that has a single row of fruit trees arranged from left to right. The trees are
 * represented by an integer array fruits where fruits[i] is the type of fruit the i^th tree produces.
 *
 * You want to collect as much fruit as possible. However, the owner has some strict rules that you must follow:
 *
 * - You only have two baskets, and each basket can only hold a single type of fruit. There is no limit on
 * the amount of fruit each basket can hold.
 *
 * - Starting from any tree of your choice, you must pick exactly one fruit from every tree (including the
 * start tree) while moving to the right. The picked fruits must fit in one of your baskets.
 *
 * - Once you reach a tree with fruit that cannot fit in your baskets, you must stop.
 *
 * Given the integer array fruits, return the maximum number of fruits you can pick.
 *
 * Example 1:
 *
 * Input: fruits = [1,2,1]
 * Output: 3
 * Explanation: We can pick from all 3 trees.
 *
 * Example 2:
 *
 * Input: fruits = [0,1,2,2]
 * Output: 3
 * Explanation: We can pick from trees [1,2,2].
 * If we had started at the first tree, we would only pick from trees [0,1].
 *
 * Example 3:
 *
 * Input: fruits = [1,2,3,2,2]
 * Output: 4
 * Explanation: We can pick from trees [2,3,2,2].
 * If we had started at the first tree, we would only pick from trees [1,2].
 *
 * Constraints:
 *
 * - 1 <= fruits.length <= 10^5
 *
 * - 0 <= fruits[i] < fruits.length
 */
public class Solution0904_FruitIntoBaskets_Approach3 {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        HashMap<Integer, Integer> fruitCounts = new HashMap<>();
        int windowStart = 0, maxLength = 0;

        for (int windowEnd = 0; windowEnd < n; windowEnd++) {
            fruitCounts.put(fruits[windowEnd], fruitCounts.getOrDefault(fruits[windowEnd], 0) + 1);

            while (fruitCounts.size() > 2) {
                fruitCounts.put(fruits[windowStart], fruitCounts.get(fruits[windowStart]) - 1);
                if (fruitCounts.get(fruits[windowStart]) == 0) {
                    fruitCounts.remove(fruits[windowStart]);
                }
                windowStart++;
            }

            maxLength = Math.max(maxLength, windowEnd - windowStart + 1);
        }

        return maxLength;
    }
}
