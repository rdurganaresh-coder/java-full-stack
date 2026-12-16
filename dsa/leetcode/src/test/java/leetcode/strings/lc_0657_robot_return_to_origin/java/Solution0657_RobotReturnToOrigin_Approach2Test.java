package leetcode.strings.lc_0657_robot_return_to_origin.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0657_RobotReturnToOrigin_Approach2}.
 * Problem: Robot Return to Origin - https://leetcode.com/problems/robot-return-to-origin/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0657_RobotReturnToOrigin_Approach2Test {

    private final Solution0657_RobotReturnToOrigin_Approach2 solution = new Solution0657_RobotReturnToOrigin_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  moves = "UD"
        // Output: true
        String moves = "UD";
        boolean expected = true;

        boolean actual = solution.judgeCircle(moves);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  moves = "LL"
        // Output: false
        String moves = "LL";
        boolean expected = false;

        boolean actual = solution.judgeCircle(moves);

        assertEquals(expected, actual);
    }
}
