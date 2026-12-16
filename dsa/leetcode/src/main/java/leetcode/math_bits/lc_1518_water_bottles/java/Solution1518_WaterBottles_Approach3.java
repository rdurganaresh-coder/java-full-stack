package leetcode.math_bits.lc_1518_water_bottles.java;

// Problem: Water Bottles
// Approach 3/3: 💧🥤 O(1) One-Liner Formula Solution | 100% Beats | Math Trick 💡⚡| C++ | JAVA | PYTHON | JAVASCRIPT
// Source: https://leetcode.com/problems/water-bottles/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1518 - Water Bottles (Easy)
 *
 * There are numBottles water bottles that are initially full of water. You can exchange numExchange empty
 * water bottles from the market with one full water bottle.
 *
 * The operation of drinking a full water bottle turns it into an empty bottle.
 *
 * Given the two integers numBottles and numExchange, return the maximum number of water bottles you can drink.
 *
 * Example 1:
 *
 * Input: numBottles = 9, numExchange = 3
 * Output: 13
 * Explanation: You can exchange 3 empty bottles to get 1 full water bottle.
 * Number of water bottles you can drink: 9 + 3 + 1 = 13.
 *
 * Example 2:
 *
 * Input: numBottles = 15, numExchange = 4
 * Output: 19
 * Explanation: You can exchange 4 empty bottles to get 1 full water bottle.
 * Number of water bottles you can drink: 15 + 3 + 1 = 19.
 *
 * Constraints:
 *
 * - 1 <= numBottles <= 100
 *
 * - 2 <= numExchange <= 100
 */
public class Solution1518_WaterBottles_Approach3 {
    public int numWaterBottles(int numBottles, int numExchange) {
        return numBottles + (numBottles - 1) / (numExchange - 1);
    }
}
