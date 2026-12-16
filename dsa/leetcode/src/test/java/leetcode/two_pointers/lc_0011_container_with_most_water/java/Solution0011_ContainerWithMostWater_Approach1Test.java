package leetcode.two_pointers.lc_0011_container_with_most_water.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0011_ContainerWithMostWater_Approach1}.
 * Problem: Container With Most Water - https://leetcode.com/problems/container-with-most-water/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0011_ContainerWithMostWater_Approach1Test {

    private final Solution0011_ContainerWithMostWater_Approach1 solution = new Solution0011_ContainerWithMostWater_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  height = [1,8,6,2,5,4,8,3,7]
        // Output: 49
        int[] height = new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7};
        int expected = 49;

        int actual = solution.maxArea(height);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  height = [1,1]
        // Output: 1
        int[] height = new int[]{1, 1};
        int expected = 1;

        int actual = solution.maxArea(height);

        assertEquals(expected, actual);
    }
}
