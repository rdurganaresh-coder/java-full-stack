package leetcode.math_bits.lc_1041_robot_bounded_in_circle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1041_RobotBoundedInCircle}.
 * Problem: Robot Bounded In Circle - https://leetcode.com/problems/robot-bounded-in-circle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1041_RobotBoundedInCircleTest {

    private final Solution1041_RobotBoundedInCircle solution = new Solution1041_RobotBoundedInCircle();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  instructions = "GGLLGG"
        // Output: true
        String instructions = "GGLLGG";
        boolean expected = true;

        boolean actual = solution.isRobotBounded(instructions);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  instructions = "GG"
        // Output: false
        String instructions = "GG";
        boolean expected = false;

        boolean actual = solution.isRobotBounded(instructions);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  instructions = "GL"
        // Output: true
        String instructions = "GL";
        boolean expected = true;

        boolean actual = solution.isRobotBounded(instructions);

        assertEquals(expected, actual);
    }
}
