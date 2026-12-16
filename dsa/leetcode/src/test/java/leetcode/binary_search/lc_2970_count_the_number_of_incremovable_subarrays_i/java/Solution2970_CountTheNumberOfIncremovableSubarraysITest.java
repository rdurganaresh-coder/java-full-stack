package leetcode.binary_search.lc_2970_count_the_number_of_incremovable_subarrays_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2970_CountTheNumberOfIncremovableSubarraysI}.
 * Problem: Count the Number of Incremovable Subarrays I - https://leetcode.com/problems/count-the-number-of-incremovable-subarrays-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2970_CountTheNumberOfIncremovableSubarraysITest {

    private final Solution2970_CountTheNumberOfIncremovableSubarraysI solution = new Solution2970_CountTheNumberOfIncremovableSubarraysI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4]
        // Output: 10
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 10;

        int actual = solution.incremovableSubarrayCount(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [6,5,7,8]
        // Output: 7
        int[] nums = new int[]{6, 5, 7, 8};
        int expected = 7;

        int actual = solution.incremovableSubarrayCount(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [8,7,6,6]
        // Output: 3
        int[] nums = new int[]{8, 7, 6, 6};
        int expected = 3;

        int actual = solution.incremovableSubarrayCount(nums);

        assertEquals(expected, actual);
    }
}
