package leetcode.math_bits.lc_2429_minimize_xor.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2429_MinimizeXor_Approach2}.
 * Problem: Minimize XOR - https://leetcode.com/problems/minimize-xor/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2429_MinimizeXor_Approach2Test {

    private final Solution2429_MinimizeXor_Approach2 solution = new Solution2429_MinimizeXor_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num1 = 3, num2 = 5
        // Output: 3
        int num1 = 3;
        int num2 = 5;
        int expected = 3;

        int actual = solution.minimizeXor(num1, num2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num1 = 1, num2 = 12
        // Output: 3
        int num1 = 1;
        int num2 = 12;
        int expected = 3;

        int actual = solution.minimizeXor(num1, num2);

        assertEquals(expected, actual);
    }
}
