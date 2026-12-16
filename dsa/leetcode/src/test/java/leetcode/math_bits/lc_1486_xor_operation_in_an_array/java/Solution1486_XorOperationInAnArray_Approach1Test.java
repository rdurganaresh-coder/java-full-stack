package leetcode.math_bits.lc_1486_xor_operation_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1486_XorOperationInAnArray_Approach1}.
 * Problem: XOR Operation in an Array - https://leetcode.com/problems/xor-operation-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1486_XorOperationInAnArray_Approach1Test {

    private final Solution1486_XorOperationInAnArray_Approach1 solution = new Solution1486_XorOperationInAnArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, start = 0
        // Output: 8
        int n = 5;
        int start = 0;
        int expected = 8;

        int actual = solution.xorOperation(n, start);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, start = 3
        // Output: 8
        int n = 4;
        int start = 3;
        int expected = 8;

        int actual = solution.xorOperation(n, start);

        assertEquals(expected, actual);
    }
}
