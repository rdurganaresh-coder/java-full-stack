package leetcode.trees.lc_1916_count_ways_to_build_rooms_in_an_ant_colony.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2}.
 * Problem: Count Ways to Build Rooms in an Ant Colony - https://leetcode.com/problems/count-ways-to-build-rooms-in-an-ant-colony/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2Test {

    private final Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2 solution = new Solution1916_CountWaysToBuildRoomsInAnAntColony_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  prevRoom = [-1,0,1]
        // Output: 1
        int[] prevRoom = new int[]{-1, 0, 1};
        int expected = 1;

        int actual = solution.waysToBuildRooms(prevRoom);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  prevRoom = [-1,0,0,1,2]
        // Output: 6
        int[] prevRoom = new int[]{-1, 0, 0, 1, 2};
        int expected = 6;

        int actual = solution.waysToBuildRooms(prevRoom);

        assertEquals(expected, actual);
    }
}
