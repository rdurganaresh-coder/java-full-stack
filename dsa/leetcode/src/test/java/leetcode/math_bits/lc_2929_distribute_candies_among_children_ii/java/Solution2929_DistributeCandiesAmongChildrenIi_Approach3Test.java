package leetcode.math_bits.lc_2929_distribute_candies_among_children_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2929_DistributeCandiesAmongChildrenIi_Approach3}.
 * Problem: Distribute Candies Among Children II - https://leetcode.com/problems/distribute-candies-among-children-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2929_DistributeCandiesAmongChildrenIi_Approach3Test {

    private final Solution2929_DistributeCandiesAmongChildrenIi_Approach3 solution = new Solution2929_DistributeCandiesAmongChildrenIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, limit = 2
        // Output: 3
        int n = 5;
        int limit = 2;
        long expected = 3L;

        long actual = solution.distributeCandies(n, limit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, limit = 3
        // Output: 10
        int n = 3;
        int limit = 3;
        long expected = 10L;

        long actual = solution.distributeCandies(n, limit);

        assertEquals(expected, actual);
    }
}
