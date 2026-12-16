package leetcode.arrays.lc_1936_add_minimum_number_of_rungs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1936_AddMinimumNumberOfRungs_Approach1}.
 * Problem: Add Minimum Number of Rungs - https://leetcode.com/problems/add-minimum-number-of-rungs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1936_AddMinimumNumberOfRungs_Approach1Test {

    private final Solution1936_AddMinimumNumberOfRungs_Approach1 solution = new Solution1936_AddMinimumNumberOfRungs_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rungs = [1,3,5,10], dist = 2
        // Output: 2
        int[] rungs = new int[]{1, 3, 5, 10};
        int dist = 2;
        int expected = 2;

        int actual = solution.addRungs(rungs, dist);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rungs = [3,6,8,10], dist = 3
        // Output: 0
        int[] rungs = new int[]{3, 6, 8, 10};
        int dist = 3;
        int expected = 0;

        int actual = solution.addRungs(rungs, dist);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  rungs = [3,4,6,7], dist = 2
        // Output: 1
        int[] rungs = new int[]{3, 4, 6, 7};
        int dist = 2;
        int expected = 1;

        int actual = solution.addRungs(rungs, dist);

        assertEquals(expected, actual);
    }
}
