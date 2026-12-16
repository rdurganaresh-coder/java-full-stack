package leetcode.binary_search.lc_2602_minimum_operations_to_make_all_array_elements_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2602_MinimumOperationsToMakeAllArrayElementsEqual}.
 * Problem: Minimum Operations to Make All Array Elements Equal - https://leetcode.com/problems/minimum-operations-to-make-all-array-elements-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2602_MinimumOperationsToMakeAllArrayElementsEqualTest {

    private final Solution2602_MinimumOperationsToMakeAllArrayElementsEqual solution = new Solution2602_MinimumOperationsToMakeAllArrayElementsEqual();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,1,6,8], queries = [1,5]
        // Output: [14,10]
        int[] nums = new int[]{3, 1, 6, 8};
        int[] queries = new int[]{1, 5};
        List<Long> expected = List.of(14L, 10L);

        List<Long> actual = solution.minOperations(nums, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,9,6,3], queries = [10]
        // Output: [20]
        int[] nums = new int[]{2, 9, 6, 3};
        int[] queries = new int[]{10};
        List<Long> expected = List.of(20L);

        List<Long> actual = solution.minOperations(nums, queries);

        assertEquals(expected, actual);
    }
}
