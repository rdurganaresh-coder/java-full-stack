package leetcode.arrays.lc_2210_count_hills_and_valleys_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2210_CountHillsAndValleysInAnArray_Approach3}.
 * Problem: Count Hills and Valleys in an Array - https://leetcode.com/problems/count-hills-and-valleys-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2210_CountHillsAndValleysInAnArray_Approach3Test {

    private final Solution2210_CountHillsAndValleysInAnArray_Approach3 solution = new Solution2210_CountHillsAndValleysInAnArray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,4,1,1,6,5]
        // Output: 3
        int[] nums = new int[]{2, 4, 1, 1, 6, 5};
        int expected = 3;

        int actual = solution.countHillValley(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [6,6,5,5,4,1]
        // Output: 0
        int[] nums = new int[]{6, 6, 5, 5, 4, 1};
        int expected = 0;

        int actual = solution.countHillValley(nums);

        assertEquals(expected, actual);
    }
}
