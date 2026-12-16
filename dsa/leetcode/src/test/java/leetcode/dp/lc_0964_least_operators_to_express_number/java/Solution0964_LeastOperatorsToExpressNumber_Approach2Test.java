package leetcode.dp.lc_0964_least_operators_to_express_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0964_LeastOperatorsToExpressNumber_Approach2}.
 * Problem: Least Operators to Express Number - https://leetcode.com/problems/least-operators-to-express-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0964_LeastOperatorsToExpressNumber_Approach2Test {

    private final Solution0964_LeastOperatorsToExpressNumber_Approach2 solution = new Solution0964_LeastOperatorsToExpressNumber_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  x = 3, target = 19
        // Output: 5
        int x = 3;
        int target = 19;
        int expected = 5;

        int actual = solution.leastOpsExpressTarget(x, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  x = 5, target = 501
        // Output: 8
        int x = 5;
        int target = 501;
        int expected = 8;

        int actual = solution.leastOpsExpressTarget(x, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  x = 100, target = 100000000
        // Output: 3
        int x = 100;
        int target = 100000000;
        int expected = 3;

        int actual = solution.leastOpsExpressTarget(x, target);

        assertEquals(expected, actual);
    }
}
