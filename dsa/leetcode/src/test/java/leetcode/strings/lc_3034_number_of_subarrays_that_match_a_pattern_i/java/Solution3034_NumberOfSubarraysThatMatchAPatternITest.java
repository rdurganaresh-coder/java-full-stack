package leetcode.strings.lc_3034_number_of_subarrays_that_match_a_pattern_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3034_NumberOfSubarraysThatMatchAPatternI}.
 * Problem: Number of Subarrays That Match a Pattern I - https://leetcode.com/problems/number-of-subarrays-that-match-a-pattern-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3034_NumberOfSubarraysThatMatchAPatternITest {

    private final Solution3034_NumberOfSubarraysThatMatchAPatternI solution = new Solution3034_NumberOfSubarraysThatMatchAPatternI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5,6], pattern = [1,1]
        // Output: 4
        int[] nums = new int[]{1, 2, 3, 4, 5, 6};
        int[] pattern = new int[]{1, 1};
        int expected = 4;

        int actual = solution.countMatchingSubarrays(nums, pattern);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,4,4,1,3,5,5,3], pattern = [1,0,-1]
        // Output: 2
        int[] nums = new int[]{1, 4, 4, 1, 3, 5, 5, 3};
        int[] pattern = new int[]{1, 0, -1};
        int expected = 2;

        int actual = solution.countMatchingSubarrays(nums, pattern);

        assertEquals(expected, actual);
    }
}
