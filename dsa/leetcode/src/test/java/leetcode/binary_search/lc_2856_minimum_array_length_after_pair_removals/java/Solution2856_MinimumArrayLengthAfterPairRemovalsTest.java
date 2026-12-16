package leetcode.binary_search.lc_2856_minimum_array_length_after_pair_removals.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2856_MinimumArrayLengthAfterPairRemovals}.
 * Problem: Minimum Array Length After Pair Removals - https://leetcode.com/problems/minimum-array-length-after-pair-removals/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2856_MinimumArrayLengthAfterPairRemovalsTest {

    private final Solution2856_MinimumArrayLengthAfterPairRemovals solution = new Solution2856_MinimumArrayLengthAfterPairRemovals();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4]
        // Output: 0
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4));
        int expected = 0;

        int actual = solution.minLengthAfterRemovals(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,2,2,3,3]
        // Output: 0
        List<Integer> nums = new ArrayList<>(List.of(1, 1, 2, 2, 3, 3));
        int expected = 0;

        int actual = solution.minLengthAfterRemovals(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1000000000,1000000000]
        // Output: 2
        List<Integer> nums = new ArrayList<>(List.of(1000000000, 1000000000));
        int expected = 2;

        int actual = solution.minLengthAfterRemovals(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  nums = [2,3,4,4,4]
        // Output: 1
        List<Integer> nums = new ArrayList<>(List.of(2, 3, 4, 4, 4));
        int expected = 1;

        int actual = solution.minLengthAfterRemovals(nums);

        assertEquals(expected, actual);
    }
}
