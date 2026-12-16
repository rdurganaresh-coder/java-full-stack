package leetcode.math_bits.lc_0645_set_mismatch.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0645_SetMismatch}.
 * Problem: Set Mismatch - https://leetcode.com/problems/set-mismatch/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0645_SetMismatchTest {

    private final Solution0645_SetMismatch solution = new Solution0645_SetMismatch();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,2,4]
        // Output: [2,3]
        int[] nums = new int[]{1, 2, 2, 4};
        int[] expected = new int[]{2, 3};

        int[] actual = solution.findErrorNums(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1]
        // Output: [1,2]
        int[] nums = new int[]{1, 1};
        int[] expected = new int[]{1, 2};

        int[] actual = solution.findErrorNums(nums);

        assertArrayEquals(expected, actual);
    }
}
