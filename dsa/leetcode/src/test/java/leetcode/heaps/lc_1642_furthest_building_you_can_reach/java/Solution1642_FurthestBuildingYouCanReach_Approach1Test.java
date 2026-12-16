package leetcode.heaps.lc_1642_furthest_building_you_can_reach.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1642_FurthestBuildingYouCanReach_Approach1}.
 * Problem: Furthest Building You Can Reach - https://leetcode.com/problems/furthest-building-you-can-reach/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1642_FurthestBuildingYouCanReach_Approach1Test {

    private final Solution1642_FurthestBuildingYouCanReach_Approach1 solution = new Solution1642_FurthestBuildingYouCanReach_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  heights = [4,2,7,6,9,14,12], bricks = 5, ladders = 1
        // Output: 4
        int[] heights = new int[]{4, 2, 7, 6, 9, 14, 12};
        int bricks = 5;
        int ladders = 1;
        int expected = 4;

        int actual = solution.furthestBuilding(heights, bricks, ladders);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  heights = [4,12,2,7,3,18,20,3,19], bricks = 10, ladders = 2
        // Output: 7
        int[] heights = new int[]{4, 12, 2, 7, 3, 18, 20, 3, 19};
        int bricks = 10;
        int ladders = 2;
        int expected = 7;

        int actual = solution.furthestBuilding(heights, bricks, ladders);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  heights = [14,3,19,3], bricks = 17, ladders = 0
        // Output: 3
        int[] heights = new int[]{14, 3, 19, 3};
        int bricks = 17;
        int ladders = 0;
        int expected = 3;

        int actual = solution.furthestBuilding(heights, bricks, ladders);

        assertEquals(expected, actual);
    }
}
