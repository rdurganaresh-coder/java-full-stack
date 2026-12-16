package leetcode.arrays.lc_2170_minimum_operations_to_make_the_array_alternating.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2170_MinimumOperationsToMakeTheArrayAlternating}.
 * Problem: Minimum Operations to Make the Array Alternating - https://leetcode.com/problems/minimum-operations-to-make-the-array-alternating/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2170_MinimumOperationsToMakeTheArrayAlternatingTest {

    private final Solution2170_MinimumOperationsToMakeTheArrayAlternating solution = new Solution2170_MinimumOperationsToMakeTheArrayAlternating();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,1,3,2,4,3]
        // Output: 3
        int[] nums = new int[]{3, 1, 3, 2, 4, 3};
        int expected = 3;

        int actual = solution.minimumOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,2,2,2]
        // Output: 2
        int[] nums = new int[]{1, 2, 2, 2, 2};
        int expected = 2;

        int actual = solution.minimumOperations(nums);

        assertEquals(expected, actual);
    }
}
