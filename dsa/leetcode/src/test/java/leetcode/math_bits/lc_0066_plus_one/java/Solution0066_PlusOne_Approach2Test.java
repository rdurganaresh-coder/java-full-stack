package leetcode.math_bits.lc_0066_plus_one.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0066_PlusOne_Approach2}.
 * Problem: Plus One - https://leetcode.com/problems/plus-one/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0066_PlusOne_Approach2Test {

    private final Solution0066_PlusOne_Approach2 solution = new Solution0066_PlusOne_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  digits = [1,2,3]
        // Output: [1,2,4]
        int[] digits = new int[]{1, 2, 3};
        int[] expected = new int[]{1, 2, 4};

        int[] actual = solution.plusOne(digits);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  digits = [4,3,2,1]
        // Output: [4,3,2,2]
        int[] digits = new int[]{4, 3, 2, 1};
        int[] expected = new int[]{4, 3, 2, 2};

        int[] actual = solution.plusOne(digits);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  digits = [9,9,9,9]
        // Output: [1,0,0,0,0]
        int[] digits = new int[]{9, 9, 9, 9};
        int[] expected = new int[]{1, 0, 0, 0, 0};

        int[] actual = solution.plusOne(digits);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  digits = [9]
        // Output: [1,0]
        int[] digits = new int[]{9};
        int[] expected = new int[]{1, 0};

        int[] actual = solution.plusOne(digits);

        assertArrayEquals(expected, actual);
    }
}
