package leetcode.dp.lc_2836_maximize_value_of_function_in_a_ball_passing_game.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2836_MaximizeValueOfFunctionInABallPassingGame}.
 * Problem: Maximize Value of Function in a Ball Passing Game - https://leetcode.com/problems/maximize-value-of-function-in-a-ball-passing-game/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2836_MaximizeValueOfFunctionInABallPassingGameTest {

    private final Solution2836_MaximizeValueOfFunctionInABallPassingGame solution = new Solution2836_MaximizeValueOfFunctionInABallPassingGame();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  receiver = [2,0,1], k = 4
        // Output: 6
        List<Integer> receiver = new ArrayList<>(List.of(2, 0, 1));
        long k = 4L;
        long expected = 6L;

        long actual = solution.getMaxFunctionValue(receiver, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  receiver = [1,1,1,2,3], k = 3
        // Output: 10
        List<Integer> receiver = new ArrayList<>(List.of(1, 1, 1, 2, 3));
        long k = 3L;
        long expected = 10L;

        long actual = solution.getMaxFunctionValue(receiver, k);

        assertEquals(expected, actual);
    }
}
