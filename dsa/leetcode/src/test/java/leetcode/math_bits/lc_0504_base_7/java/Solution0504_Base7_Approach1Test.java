package leetcode.math_bits.lc_0504_base_7.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0504_Base7_Approach1}.
 * Problem: Base 7 - https://leetcode.com/problems/base-7/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0504_Base7_Approach1Test {

    private final Solution0504_Base7_Approach1 solution = new Solution0504_Base7_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 100
        // Output: "202"
        int num = 100;
        String expected = "202";

        String actual = solution.convertToBase7(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = -7
        // Output: "-10"
        int num = -7;
        String expected = "-10";

        String actual = solution.convertToBase7(num);

        assertEquals(expected, actual);
    }
}
