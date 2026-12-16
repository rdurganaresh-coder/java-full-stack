package leetcode.trees.lc_0327_count_of_range_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0327_CountOfRangeSum}.
 * Problem: Count of Range Sum - https://leetcode.com/problems/count-of-range-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0327_CountOfRangeSumTest {

    private final Solution0327_CountOfRangeSum solution = new Solution0327_CountOfRangeSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [-2,5,-1], lower = -2, upper = 2
        // Output: 3
        int[] nums = new int[]{-2, 5, -1};
        int lower = -2;
        int upper = 2;
        int expected = 3;

        int actual = solution.countRangeSum(nums, lower, upper);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0], lower = 0, upper = 0
        // Output: 1
        int[] nums = new int[]{0};
        int lower = 0;
        int upper = 0;
        int expected = 1;

        int actual = solution.countRangeSum(nums, lower, upper);

        assertEquals(expected, actual);
    }
}
