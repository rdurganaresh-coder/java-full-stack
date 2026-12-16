package leetcode.trees.lc_2552_count_increasing_quadruplets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2552_CountIncreasingQuadruplets}.
 * Problem: Count Increasing Quadruplets - https://leetcode.com/problems/count-increasing-quadruplets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2552_CountIncreasingQuadrupletsTest {

    private final Solution2552_CountIncreasingQuadruplets solution = new Solution2552_CountIncreasingQuadruplets();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,2,4,5]
        // Output: 2
        int[] nums = new int[]{1, 3, 2, 4, 5};
        long expected = 2L;

        long actual = solution.countQuadruplets(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4]
        // Output: 0
        int[] nums = new int[]{1, 2, 3, 4};
        long expected = 0L;

        long actual = solution.countQuadruplets(nums);

        assertEquals(expected, actual);
    }
}
