package leetcode.arrays.lc_2808_minimum_seconds_to_equalize_a_circular_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2808_MinimumSecondsToEqualizeACircularArray}.
 * Problem: Minimum Seconds to Equalize a Circular Array - https://leetcode.com/problems/minimum-seconds-to-equalize-a-circular-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2808_MinimumSecondsToEqualizeACircularArrayTest {

    private final Solution2808_MinimumSecondsToEqualizeACircularArray solution = new Solution2808_MinimumSecondsToEqualizeACircularArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,1,2]
        // Output: 1
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 1, 2));
        int expected = 1;

        int actual = solution.minimumSeconds(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,1,3,3,2]
        // Output: 2
        List<Integer> nums = new ArrayList<>(List.of(2, 1, 3, 3, 2));
        int expected = 2;

        int actual = solution.minimumSeconds(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [5,5,5,5]
        // Output: 0
        List<Integer> nums = new ArrayList<>(List.of(5, 5, 5, 5));
        int expected = 0;

        int actual = solution.minimumSeconds(nums);

        assertEquals(expected, actual);
    }
}
