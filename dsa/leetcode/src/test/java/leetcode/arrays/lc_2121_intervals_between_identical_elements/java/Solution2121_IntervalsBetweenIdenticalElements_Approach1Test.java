package leetcode.arrays.lc_2121_intervals_between_identical_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2121_IntervalsBetweenIdenticalElements_Approach1}.
 * Problem: Intervals Between Identical Elements - https://leetcode.com/problems/intervals-between-identical-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2121_IntervalsBetweenIdenticalElements_Approach1Test {

    private final Solution2121_IntervalsBetweenIdenticalElements_Approach1 solution = new Solution2121_IntervalsBetweenIdenticalElements_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [2,1,3,1,2,3,3]
        // Output: [4,2,7,2,4,4,5]
        int[] nums = new int[]{2, 1, 3, 1, 2, 3, 3};
        long[] expected = new long[]{4L, 2L, 7L, 2L, 4L, 4L, 5L};

        long[] actual = solution.getDistances(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [10,5,10,10]
        // Output: [5,0,3,4]
        int[] nums = new int[]{10, 5, 10, 10};
        long[] expected = new long[]{5L, 0L, 3L, 4L};

        long[] actual = solution.getDistances(nums);

        assertArrayEquals(expected, actual);
    }
}
