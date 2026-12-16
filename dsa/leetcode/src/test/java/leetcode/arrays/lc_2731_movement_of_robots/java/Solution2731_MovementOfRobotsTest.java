package leetcode.arrays.lc_2731_movement_of_robots.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2731_MovementOfRobots}.
 * Problem: Movement of Robots - https://leetcode.com/problems/movement-of-robots/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2731_MovementOfRobotsTest {

    private final Solution2731_MovementOfRobots solution = new Solution2731_MovementOfRobots();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [-2,0,2], s = "RLL", d = 3
        // Output: 8
        int[] nums = new int[]{-2, 0, 2};
        String s = "RLL";
        int d = 3;
        int expected = 8;

        int actual = solution.sumDistance(nums, s, d);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,0], s = "RL", d = 2
        // Output: 5
        int[] nums = new int[]{1, 0};
        String s = "RL";
        int d = 2;
        int expected = 5;

        int actual = solution.sumDistance(nums, s, d);

        assertEquals(expected, actual);
    }
}
