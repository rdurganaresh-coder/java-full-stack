package leetcode.binary_search.lc_0069_sqrt_x.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0069_SqrtX_Approach1}.
 * Problem: Sqrt(x) - https://leetcode.com/problems/sqrtx/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0069_SqrtX_Approach1Test {

    private final Solution0069_SqrtX_Approach1 solution = new Solution0069_SqrtX_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  x = 4
        // Output: 2
        int x = 4;
        int expected = 2;

        int actual = solution.mySqrt(x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  x = 8
        // Output: 2
        int x = 8;
        int expected = 2;

        int actual = solution.mySqrt(x);

        assertEquals(expected, actual);
    }
}
