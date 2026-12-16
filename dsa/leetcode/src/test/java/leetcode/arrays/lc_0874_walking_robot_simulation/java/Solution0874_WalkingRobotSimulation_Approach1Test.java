package leetcode.arrays.lc_0874_walking_robot_simulation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0874_WalkingRobotSimulation_Approach1}.
 * Problem: Walking Robot Simulation - https://leetcode.com/problems/walking-robot-simulation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0874_WalkingRobotSimulation_Approach1Test {

    private final Solution0874_WalkingRobotSimulation_Approach1 solution = new Solution0874_WalkingRobotSimulation_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  commands = [4,-1,3], obstacles = []
        // Output: 25
        int[] commands = new int[]{4, -1, 3};
        int[][] obstacles = new int[][]{};
        int expected = 25;

        int actual = solution.robotSim(commands, obstacles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  commands = [4,-1,4,-2,4], obstacles = [[2,4]]
        // Output: 65
        int[] commands = new int[]{4, -1, 4, -2, 4};
        int[][] obstacles = new int[][]{{2, 4}};
        int expected = 65;

        int actual = solution.robotSim(commands, obstacles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  commands = [6,-1,-1,6], obstacles = [[0,0]]
        // Output: 36
        int[] commands = new int[]{6, -1, -1, 6};
        int[][] obstacles = new int[][]{{0, 0}};
        int expected = 36;

        int actual = solution.robotSim(commands, obstacles);

        assertEquals(expected, actual);
    }
}
