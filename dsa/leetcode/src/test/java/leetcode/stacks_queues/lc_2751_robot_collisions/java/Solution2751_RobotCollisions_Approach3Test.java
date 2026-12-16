package leetcode.stacks_queues.lc_2751_robot_collisions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2751_RobotCollisions_Approach3}.
 * Problem: Robot Collisions - https://leetcode.com/problems/robot-collisions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2751_RobotCollisions_Approach3Test {

    private final Solution2751_RobotCollisions_Approach3 solution = new Solution2751_RobotCollisions_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  positions = [5,4,3,2,1], healths = [2,17,9,15,10], directions = "RRRRR"
        // Output: [2,17,9,15,10]
        int[] positions = new int[]{5, 4, 3, 2, 1};
        int[] healths = new int[]{2, 17, 9, 15, 10};
        String directions = "RRRRR";
        List<Integer> expected = List.of(2, 17, 9, 15, 10);

        List<Integer> actual = solution.survivedRobotsHealths(positions, healths, directions);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  positions = [3,5,2,6], healths = [10,10,15,12], directions = "RLRL"
        // Output: [14]
        int[] positions = new int[]{3, 5, 2, 6};
        int[] healths = new int[]{10, 10, 15, 12};
        String directions = "RLRL";
        List<Integer> expected = List.of(14);

        List<Integer> actual = solution.survivedRobotsHealths(positions, healths, directions);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  positions = [1,2,5,6], healths = [10,10,11,11], directions = "RLRL"
        // Output: []
        int[] positions = new int[]{1, 2, 5, 6};
        int[] healths = new int[]{10, 10, 11, 11};
        String directions = "RLRL";
        List<Integer> expected = List.of();

        List<Integer> actual = solution.survivedRobotsHealths(positions, healths, directions);

        assertEquals(expected, actual);
    }
}
