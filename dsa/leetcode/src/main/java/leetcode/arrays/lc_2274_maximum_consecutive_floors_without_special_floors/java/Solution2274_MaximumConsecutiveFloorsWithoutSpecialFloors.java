package leetcode.arrays.lc_2274_maximum_consecutive_floors_without_special_floors.java;

// Problem: Maximum Consecutive Floors Without Special Floors
// Approach 1/1: Maximum Consecutive Floors Without Special Floors | Runtime Beats 95.45% & Memory 98.18%
// Source: https://leetcode.com/problems/maximum-consecutive-floors-without-special-floors/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2274 - Maximum Consecutive Floors Without Special Floors (Medium)
 *
 * Alice manages a company and has rented some floors of a building as office space. Alice has decided some
 * of these floors should be special floors, used for relaxation only.
 *
 * You are given two integers bottom and top, which denote that Alice has rented all the floors from bottom
 * to top (inclusive). You are also given the integer array special, where special[i] denotes a special
 * floor that Alice has designated for relaxation.
 *
 * Return the maximum number of consecutive floors without a special floor.
 *
 * Example 1:
 *
 * Input: bottom = 2, top = 9, special = [4,6]
 * Output: 3
 * Explanation: The following are the ranges (inclusive) of consecutive floors without a special floor:
 * - (2, 3) with a total amount of 2 floors.
 * - (5, 5) with a total amount of 1 floor.
 * - (7, 9) with a total amount of 3 floors.
 * Therefore, we return the maximum number which is 3 floors.
 *
 * Example 2:
 *
 * Input: bottom = 6, top = 8, special = [7,6,8]
 * Output: 0
 * Explanation: Every floor rented is a special floor, so we return 0.
 *
 * Constraints:
 *
 * - 1 <= special.length <= 10^5
 *
 * - 1 <= bottom <= special[i] <= top <= 10^9
 *
 * - All the values of special are unique.
 */
public class Solution2274_MaximumConsecutiveFloorsWithoutSpecialFloors {
    public int maxConsecutive(int bottom, int top, int[] special) {
        Arrays.sort(special);
        if(top - bottom + 1 == special.length) return 0;
        if(special.length == 0) return top - bottom + 1;

        int maxf = Integer.MIN_VALUE;

        for(int i=1; i<special.length; i++) {
            maxf = Math.max(maxf, special[i] - special[i-1] - 1);
        }

        maxf = Math.max(maxf, special[0] - bottom);
        maxf = Math.max(maxf, top - special[special.length - 1]);

        return maxf;
    }
}
