package leetcode.heaps.lc_2357_make_array_zero_by_subtracting_equal_amounts.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2357_MakeArrayZeroBySubtractingEqualAmounts}.
 * Problem: Make Array Zero by Subtracting Equal Amounts - https://leetcode.com/problems/make-array-zero-by-subtracting-equal-amounts/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2357_MakeArrayZeroBySubtractingEqualAmountsTest {

    private final Solution2357_MakeArrayZeroBySubtractingEqualAmounts solution = new Solution2357_MakeArrayZeroBySubtractingEqualAmounts();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,5,0,3,5]
        // Output: 3
        int[] nums = new int[]{1, 5, 0, 3, 5};
        int expected = 3;

        int actual = solution.minimumOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0]
        // Output: 0
        int[] nums = new int[]{0};
        int expected = 0;

        int actual = solution.minimumOperations(nums);

        assertEquals(expected, actual);
    }
}
