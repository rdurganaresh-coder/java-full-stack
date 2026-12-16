package leetcode.math_bits.lc_2864_maximum_odd_binary_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2864_MaximumOddBinaryNumber_Approach3}.
 * Problem: Maximum Odd Binary Number - https://leetcode.com/problems/maximum-odd-binary-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2864_MaximumOddBinaryNumber_Approach3Test {

    private final Solution2864_MaximumOddBinaryNumber_Approach3 solution = new Solution2864_MaximumOddBinaryNumber_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "010"
        // Output: "001"
        String s = "010";
        String expected = "001";

        String actual = solution.maximumOddBinaryNumber(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "0101"
        // Output: "1001"
        String s = "0101";
        String expected = "1001";

        String actual = solution.maximumOddBinaryNumber(s);

        assertEquals(expected, actual);
    }
}
