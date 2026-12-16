package leetcode.dp.lc_2787_ways_to_express_an_integer_as_sum_of_powers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach3}.
 * Problem: Ways to Express an Integer as Sum of Powers - https://leetcode.com/problems/ways-to-express-an-integer-as-sum-of-powers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach3Test {

    private final Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach3 solution = new Solution2787_WaysToExpressAnIntegerAsSumOfPowers_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 10, x = 2
        // Output: 1
        int n = 10;
        int x = 2;
        int expected = 1;

        int actual = solution.numberOfWays(n, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, x = 1
        // Output: 2
        int n = 4;
        int x = 1;
        int expected = 2;

        int actual = solution.numberOfWays(n, x);

        assertEquals(expected, actual);
    }
}
