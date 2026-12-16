package leetcode.binary_search.lc_2817_minimum_absolute_difference_between_elements_with_constraint.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2817_MinimumAbsoluteDifferenceBetweenElementsWithConstraint}.
 * Problem: Minimum Absolute Difference Between Elements With Constraint - https://leetcode.com/problems/minimum-absolute-difference-between-elements-with-constraint/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2817_MinimumAbsoluteDifferenceBetweenElementsWithConstraintTest {

    private final Solution2817_MinimumAbsoluteDifferenceBetweenElementsWithConstraint solution = new Solution2817_MinimumAbsoluteDifferenceBetweenElementsWithConstraint();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,3,2,4], x = 2
        // Output: 0
        List<Integer> nums = new ArrayList<>(List.of(4, 3, 2, 4));
        int x = 2;
        int expected = 0;

        int actual = solution.minAbsoluteDifference(nums, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,3,2,10,15], x = 1
        // Output: 1
        List<Integer> nums = new ArrayList<>(List.of(5, 3, 2, 10, 15));
        int x = 1;
        int expected = 1;

        int actual = solution.minAbsoluteDifference(nums, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,4], x = 3
        // Output: 3
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4));
        int x = 3;
        int expected = 3;

        int actual = solution.minAbsoluteDifference(nums, x);

        assertEquals(expected, actual);
    }
}
