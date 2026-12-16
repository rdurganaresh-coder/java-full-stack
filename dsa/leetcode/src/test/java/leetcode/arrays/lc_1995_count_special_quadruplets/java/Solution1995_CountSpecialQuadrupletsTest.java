package leetcode.arrays.lc_1995_count_special_quadruplets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1995_CountSpecialQuadruplets}.
 * Problem: Count Special Quadruplets - https://leetcode.com/problems/count-special-quadruplets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1995_CountSpecialQuadrupletsTest {

    private final Solution1995_CountSpecialQuadruplets solution = new Solution1995_CountSpecialQuadruplets();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,6]
        // Output: 1
        int[] nums = new int[]{1, 2, 3, 6};
        int expected = 1;

        int actual = solution.countQuadruplets(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,3,6,4,5]
        // Output: 0
        int[] nums = new int[]{3, 3, 6, 4, 5};
        int expected = 0;

        int actual = solution.countQuadruplets(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,1,3,5]
        // Output: 4
        int[] nums = new int[]{1, 1, 1, 3, 5};
        int expected = 4;

        int actual = solution.countQuadruplets(nums);

        assertEquals(expected, actual);
    }
}
