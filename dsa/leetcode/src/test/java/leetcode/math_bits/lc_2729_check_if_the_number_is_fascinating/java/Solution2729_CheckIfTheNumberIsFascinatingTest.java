package leetcode.math_bits.lc_2729_check_if_the_number_is_fascinating.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2729_CheckIfTheNumberIsFascinating}.
 * Problem: Check if The Number is Fascinating - https://leetcode.com/problems/check-if-the-number-is-fascinating/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2729_CheckIfTheNumberIsFascinatingTest {

    private final Solution2729_CheckIfTheNumberIsFascinating solution = new Solution2729_CheckIfTheNumberIsFascinating();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 192
        // Output: true
        int n = 192;
        boolean expected = true;

        boolean actual = solution.isFascinating(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 100
        // Output: false
        int n = 100;
        boolean expected = false;

        boolean actual = solution.isFascinating(n);

        assertEquals(expected, actual);
    }
}
