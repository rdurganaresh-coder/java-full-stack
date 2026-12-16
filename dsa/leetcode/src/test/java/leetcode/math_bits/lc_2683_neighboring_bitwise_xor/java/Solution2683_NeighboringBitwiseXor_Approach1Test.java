package leetcode.math_bits.lc_2683_neighboring_bitwise_xor.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2683_NeighboringBitwiseXor_Approach1}.
 * Problem: Neighboring Bitwise XOR - https://leetcode.com/problems/neighboring-bitwise-xor/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2683_NeighboringBitwiseXor_Approach1Test {

    private final Solution2683_NeighboringBitwiseXor_Approach1 solution = new Solution2683_NeighboringBitwiseXor_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  derived = [1,1,0]
        // Output: true
        int[] derived = new int[]{1, 1, 0};
        boolean expected = true;

        boolean actual = solution.doesValidArrayExist(derived);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  derived = [1,1]
        // Output: true
        int[] derived = new int[]{1, 1};
        boolean expected = true;

        boolean actual = solution.doesValidArrayExist(derived);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  derived = [1,0]
        // Output: false
        int[] derived = new int[]{1, 0};
        boolean expected = false;

        boolean actual = solution.doesValidArrayExist(derived);

        assertEquals(expected, actual);
    }
}
