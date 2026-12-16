package leetcode.math_bits.lc_1323_maximum_69_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1323_Maximum69Number_Approach3}.
 * Problem: Maximum 69 Number - https://leetcode.com/problems/maximum-69-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1323_Maximum69Number_Approach3Test {

    private final Solution1323_Maximum69Number_Approach3 solution = new Solution1323_Maximum69Number_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 9669
        // Output: 9969
        int num = 9669;
        int expected = 9969;

        int actual = solution.maximum69Number(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 9996
        // Output: 9999
        int num = 9996;
        int expected = 9999;

        int actual = solution.maximum69Number(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = 9999
        // Output: 9999
        int num = 9999;
        int expected = 9999;

        int actual = solution.maximum69Number(num);

        assertEquals(expected, actual);
    }
}
