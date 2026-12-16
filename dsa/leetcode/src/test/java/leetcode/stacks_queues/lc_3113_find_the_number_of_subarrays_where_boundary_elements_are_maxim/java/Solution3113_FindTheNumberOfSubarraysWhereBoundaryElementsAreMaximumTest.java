package leetcode.stacks_queues.lc_3113_find_the_number_of_subarrays_where_boundary_elements_are_maxim.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3113_FindTheNumberOfSubarraysWhereBoundaryElementsAreMaximum}.
 * Problem: Find the Number of Subarrays Where Boundary Elements Are Maximum - https://leetcode.com/problems/find-the-number-of-subarrays-where-boundary-elements-are-maximum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3113_FindTheNumberOfSubarraysWhereBoundaryElementsAreMaximumTest {

    private final Solution3113_FindTheNumberOfSubarraysWhereBoundaryElementsAreMaximum solution = new Solution3113_FindTheNumberOfSubarraysWhereBoundaryElementsAreMaximum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,4,3,3,2]
        // Output: 6
        int[] nums = new int[]{1, 4, 3, 3, 2};
        long expected = 6L;

        long actual = solution.numberOfSubarrays(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,3,3]
        // Output: 6
        int[] nums = new int[]{3, 3, 3};
        long expected = 6L;

        long actual = solution.numberOfSubarrays(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1]
        // Output: 1
        int[] nums = new int[]{1};
        long expected = 1L;

        long actual = solution.numberOfSubarrays(nums);

        assertEquals(expected, actual);
    }
}
