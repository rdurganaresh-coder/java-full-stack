package leetcode.dp.lc_0396_rotate_function.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0396_RotateFunction_Approach3}.
 * Problem: Rotate Function - https://leetcode.com/problems/rotate-function/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0396_RotateFunction_Approach3Test {

    private final Solution0396_RotateFunction_Approach3 solution = new Solution0396_RotateFunction_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,3,2,6]
        // Output: 26
        int[] nums = new int[]{4, 3, 2, 6};
        int expected = 26;

        int actual = solution.maxRotateFunction(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [100]
        // Output: 0
        int[] nums = new int[]{100};
        int expected = 0;

        int actual = solution.maxRotateFunction(nums);

        assertEquals(expected, actual);
    }
}
