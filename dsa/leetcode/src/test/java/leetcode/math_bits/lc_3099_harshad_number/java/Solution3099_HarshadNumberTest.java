package leetcode.math_bits.lc_3099_harshad_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3099_HarshadNumber}.
 * Problem: Harshad Number - https://leetcode.com/problems/harshad-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3099_HarshadNumberTest {

    private final Solution3099_HarshadNumber solution = new Solution3099_HarshadNumber();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  x = 18
        // Output: 9
        int x = 18;
        int expected = 9;

        int actual = solution.sumOfTheDigitsOfHarshadNumber(x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  x = 23
        // Output: -1
        int x = 23;
        int expected = -1;

        int actual = solution.sumOfTheDigitsOfHarshadNumber(x);

        assertEquals(expected, actual);
    }
}
