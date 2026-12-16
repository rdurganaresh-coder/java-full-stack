package leetcode.math_bits.lc_2366_minimum_replacements_to_sort_the_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2366_MinimumReplacementsToSortTheArray}.
 * Problem: Minimum Replacements to Sort the Array - https://leetcode.com/problems/minimum-replacements-to-sort-the-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2366_MinimumReplacementsToSortTheArrayTest {

    private final Solution2366_MinimumReplacementsToSortTheArray solution = new Solution2366_MinimumReplacementsToSortTheArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,9,3]
        // Output: 2
        int[] nums = new int[]{3, 9, 3};
        long expected = 2L;

        long actual = solution.minimumReplacement(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,5]
        // Output: 0
        int[] nums = new int[]{1, 2, 3, 4, 5};
        long expected = 0L;

        long actual = solution.minimumReplacement(nums);

        assertEquals(expected, actual);
    }
}
