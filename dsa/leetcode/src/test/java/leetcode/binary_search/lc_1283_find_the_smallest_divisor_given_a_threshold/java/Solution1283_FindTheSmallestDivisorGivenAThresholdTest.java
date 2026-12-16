package leetcode.binary_search.lc_1283_find_the_smallest_divisor_given_a_threshold.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1283_FindTheSmallestDivisorGivenAThreshold}.
 * Problem: Find the Smallest Divisor Given a Threshold - https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1283_FindTheSmallestDivisorGivenAThresholdTest {

    private final Solution1283_FindTheSmallestDivisorGivenAThreshold solution = new Solution1283_FindTheSmallestDivisorGivenAThreshold();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,5,9], threshold = 6
        // Output: 5
        int[] nums = new int[]{1, 2, 5, 9};
        int threshold = 6;
        int expected = 5;

        int actual = solution.smallestDivisor(nums, threshold);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [44,22,33,11,1], threshold = 5
        // Output: 44
        int[] nums = new int[]{44, 22, 33, 11, 1};
        int threshold = 5;
        int expected = 44;

        int actual = solution.smallestDivisor(nums, threshold);

        assertEquals(expected, actual);
    }
}
