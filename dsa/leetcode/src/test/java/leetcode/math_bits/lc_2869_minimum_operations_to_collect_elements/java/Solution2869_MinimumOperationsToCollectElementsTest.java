package leetcode.math_bits.lc_2869_minimum_operations_to_collect_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2869_MinimumOperationsToCollectElements}.
 * Problem: Minimum Operations to Collect Elements - https://leetcode.com/problems/minimum-operations-to-collect-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2869_MinimumOperationsToCollectElementsTest {

    private final Solution2869_MinimumOperationsToCollectElements solution = new Solution2869_MinimumOperationsToCollectElements();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,1,5,4,2], k = 2
        // Output: 4
        List<Integer> nums = new ArrayList<>(List.of(3, 1, 5, 4, 2));
        int k = 2;
        int expected = 4;

        int actual = solution.minOperations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,1,5,4,2], k = 5
        // Output: 5
        List<Integer> nums = new ArrayList<>(List.of(3, 1, 5, 4, 2));
        int k = 5;
        int expected = 5;

        int actual = solution.minOperations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,2,5,3,1], k = 3
        // Output: 4
        List<Integer> nums = new ArrayList<>(List.of(3, 2, 5, 3, 1));
        int k = 3;
        int expected = 4;

        int actual = solution.minOperations(nums, k);

        assertEquals(expected, actual);
    }
}
