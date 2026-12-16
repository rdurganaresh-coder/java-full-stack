package leetcode.two_pointers.lc_0016_3sum_closest.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0016_Problem3sumClosest_Approach1}.
 * Problem: 3Sum Closest - https://leetcode.com/problems/3sum-closest/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0016_Problem3sumClosest_Approach1Test {

    private final Solution0016_Problem3sumClosest_Approach1 solution = new Solution0016_Problem3sumClosest_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [-1,2,1,-4], target = 1
        // Output: 2
        int[] nums = new int[]{-1, 2, 1, -4};
        int target = 1;
        int expected = 2;

        int actual = solution.threeSumClosest(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,0,0], target = 1
        // Output: 0
        int[] nums = new int[]{0, 0, 0};
        int target = 1;
        int expected = 0;

        int actual = solution.threeSumClosest(nums, target);

        assertEquals(expected, actual);
    }
}
