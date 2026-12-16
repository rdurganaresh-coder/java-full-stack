package leetcode.dp.lc_2919_minimum_increment_operations_to_make_array_beautiful.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2919_MinimumIncrementOperationsToMakeArrayBeautiful}.
 * Problem: Minimum Increment Operations to Make Array Beautiful - https://leetcode.com/problems/minimum-increment-operations-to-make-array-beautiful/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2919_MinimumIncrementOperationsToMakeArrayBeautifulTest {

    private final Solution2919_MinimumIncrementOperationsToMakeArrayBeautiful solution = new Solution2919_MinimumIncrementOperationsToMakeArrayBeautiful();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,0,0,2], k = 4
        // Output: 3
        int[] nums = new int[]{2, 3, 0, 0, 2};
        int k = 4;
        long expected = 3L;

        long actual = solution.minIncrementOperations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,1,3,3], k = 5
        // Output: 2
        int[] nums = new int[]{0, 1, 3, 3};
        int k = 5;
        long expected = 2L;

        long actual = solution.minIncrementOperations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,2], k = 1
        // Output: 0
        int[] nums = new int[]{1, 1, 2};
        int k = 1;
        long expected = 0L;

        long actual = solution.minIncrementOperations(nums, k);

        assertEquals(expected, actual);
    }
}
