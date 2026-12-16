package leetcode.math_bits.lc_2928_distribute_candies_among_children_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2928_DistributeCandiesAmongChildrenI}.
 * Problem: Distribute Candies Among Children I - https://leetcode.com/problems/distribute-candies-among-children-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2928_DistributeCandiesAmongChildrenITest {

    private final Solution2928_DistributeCandiesAmongChildrenI solution = new Solution2928_DistributeCandiesAmongChildrenI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, limit = 2
        // Output: 3
        int n = 5;
        int limit = 2;
        int expected = 3;

        int actual = solution.distributeCandies(n, limit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, limit = 3
        // Output: 10
        int n = 3;
        int limit = 3;
        int expected = 10;

        int actual = solution.distributeCandies(n, limit);

        assertEquals(expected, actual);
    }
}
