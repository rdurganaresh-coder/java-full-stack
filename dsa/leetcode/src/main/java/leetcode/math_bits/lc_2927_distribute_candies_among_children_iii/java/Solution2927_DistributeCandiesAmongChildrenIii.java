package leetcode.math_bits.lc_2927_distribute_candies_among_children_iii.java;

// Problem: Distribute Candies Among Children III
// Approach 1/1: Official Editorial #1
// Source: https://leetcode.com/problems/distribute-candies-among-children-iii/

import java.util.*;

public class Solution2927_DistributeCandiesAmongChildrenIii {

    public long distributeCandies(int n, int limit) {
        return (
            cal(n + 2) -
            3 * cal(n - limit + 1) +
            3 * cal(n - (limit + 1) * 2 + 2) -
            cal(n - 3 * (limit + 1) + 2)
        );
    }

    public long cal(int x) {
        if (x < 0) {
            return 0;
        }
        return ((long) x * (x - 1)) / 2;
    }
}
