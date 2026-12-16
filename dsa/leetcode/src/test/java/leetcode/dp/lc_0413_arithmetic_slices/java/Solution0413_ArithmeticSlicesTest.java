package leetcode.dp.lc_0413_arithmetic_slices.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0413_ArithmeticSlices}.
 * Problem: Arithmetic Slices - https://leetcode.com/problems/arithmetic-slices/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0413_ArithmeticSlicesTest {

    private final Solution0413_ArithmeticSlices solution = new Solution0413_ArithmeticSlices();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4]
        // Output: 3
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 3;

        int actual = solution.numberOfArithmeticSlices(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1]
        // Output: 0
        int[] nums = new int[]{1};
        int expected = 0;

        int actual = solution.numberOfArithmeticSlices(nums);

        assertEquals(expected, actual);
    }
}
