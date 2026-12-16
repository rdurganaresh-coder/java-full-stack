package leetcode.binary_search.lc_2972_count_the_number_of_incremovable_subarrays_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2972_CountTheNumberOfIncremovableSubarraysIi}.
 * Problem: Count the Number of Incremovable Subarrays II - https://leetcode.com/problems/count-the-number-of-incremovable-subarrays-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2972_CountTheNumberOfIncremovableSubarraysIiTest {

    private final Solution2972_CountTheNumberOfIncremovableSubarraysIi solution = new Solution2972_CountTheNumberOfIncremovableSubarraysIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4]
        // Output: 10
        int[] nums = new int[]{1, 2, 3, 4};
        long expected = 10L;

        long actual = solution.incremovableSubarrayCount(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [6,5,7,8]
        // Output: 7
        int[] nums = new int[]{6, 5, 7, 8};
        long expected = 7L;

        long actual = solution.incremovableSubarrayCount(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [8,7,6,6]
        // Output: 3
        int[] nums = new int[]{8, 7, 6, 6};
        long expected = 3L;

        long actual = solution.incremovableSubarrayCount(nums);

        assertEquals(expected, actual);
    }
}
