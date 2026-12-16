package leetcode.math_bits.lc_2550_count_collisions_of_monkeys_on_a_polygon.java;

// Problem: Count Collisions of Monkeys on a Polygon
// Approach 1/1: Easy Math + Fast Power | Java Solution
// Source: https://leetcode.com/problems/count-collisions-of-monkeys-on-a-polygon/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2550 - Count Collisions of Monkeys on a Polygon (Medium)
 *
 * There is a regular convex polygon with n vertices. The vertices are labeled from 0 to n - 1 in a
 * clockwise direction, and each vertex has exactly one monkey. The following figure shows a convex polygon
 * of 6 vertices.
 *
 * Simultaneously, each monkey moves to a neighboring vertex. A collision happens if at least two monkeys
 * reside on the same vertex after the movement or intersect on an edge.
 *
 * Return the number of ways the monkeys can move so that at least one collision happens. Since the answer
 * may be very large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: n = 3
 *
 * Output: 6
 *
 * Explanation:
 *
 * There are 8 total possible movements.
 *
 * Two ways such that they collide at some point are:
 *
 * - Monkey 1 moves in a clockwise direction; monkey 2 moves in an anticlockwise direction; monkey 3 moves
 * in a clockwise direction. Monkeys 1 and 2 collide.
 *
 * - Monkey 1 moves in an anticlockwise direction; monkey 2 moves in an anticlockwise direction; monkey 3
 * moves in a clockwise direction. Monkeys 1 and 3 collide.
 *
 * Example 2:
 *
 * Input: n = 4
 *
 * Output: 14
 *
 * Constraints:
 *
 * - 3 <= n <= 10^9
 */
public class Solution2550_CountCollisionsOfMonkeysOnAPolygon {
    static final long MOD = 1000000007;
    public int monkeyMove(int n) {
        long ans = (pow(n) - 2 + MOD) % MOD;
        return (int) ans;
    }
    public static long pow(int n) {
        if (n == 0) return 1;      
        if (n == 1) return 2;

        long half = pow(n / 2);
        long res = (half * half) % MOD;
        if (n % 2 == 1) {
            res = (res * 2) % MOD;
        }
        return res;
    }
}
