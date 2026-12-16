package leetcode.arrays.lc_3028_ant_on_the_boundary.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3028_AntOnTheBoundary}.
 * Problem: Ant on the Boundary - https://leetcode.com/problems/ant-on-the-boundary/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3028_AntOnTheBoundaryTest {

    private final Solution3028_AntOnTheBoundary solution = new Solution3028_AntOnTheBoundary();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,-5]
        // Output: 1
        int[] nums = new int[]{2, 3, -5};
        int expected = 1;

        int actual = solution.returnToBoundaryCount(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,2,-3,-4]
        // Output: 0
        int[] nums = new int[]{3, 2, -3, -4};
        int expected = 0;

        int actual = solution.returnToBoundaryCount(nums);

        assertEquals(expected, actual);
    }
}
