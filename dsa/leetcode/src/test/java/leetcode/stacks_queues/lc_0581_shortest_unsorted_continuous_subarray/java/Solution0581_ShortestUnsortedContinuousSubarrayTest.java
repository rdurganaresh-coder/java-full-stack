package leetcode.stacks_queues.lc_0581_shortest_unsorted_continuous_subarray.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0581_ShortestUnsortedContinuousSubarray}.
 * Problem: Shortest Unsorted Continuous Subarray - https://leetcode.com/problems/shortest-unsorted-continuous-subarray/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0581_ShortestUnsortedContinuousSubarrayTest {

    private final Solution0581_ShortestUnsortedContinuousSubarray solution = new Solution0581_ShortestUnsortedContinuousSubarray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,6,4,8,10,9,15]
        // Output: 5
        int[] nums = new int[]{2, 6, 4, 8, 10, 9, 15};
        int expected = 5;

        int actual = solution.findUnsortedSubarray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4]
        // Output: 0
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 0;

        int actual = solution.findUnsortedSubarray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1]
        // Output: 0
        int[] nums = new int[]{1};
        int expected = 0;

        int actual = solution.findUnsortedSubarray(nums);

        assertEquals(expected, actual);
    }
}
