package leetcode.strings.lc_3248_snake_in_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3248_SnakeInMatrix}.
 * Problem: Snake in Matrix - https://leetcode.com/problems/snake-in-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3248_SnakeInMatrixTest {

    private final Solution3248_SnakeInMatrix solution = new Solution3248_SnakeInMatrix();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, commands = ["RIGHT","DOWN"]
        // Output: 3
        int n = 2;
        List<String> commands = new ArrayList<>(List.of("RIGHT", "DOWN"));
        int expected = 3;

        int actual = solution.finalPositionOfSnake(n, commands);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, commands = ["DOWN","RIGHT","UP"]
        // Output: 1
        int n = 3;
        List<String> commands = new ArrayList<>(List.of("DOWN", "RIGHT", "UP"));
        int expected = 1;

        int actual = solution.finalPositionOfSnake(n, commands);

        assertEquals(expected, actual);
    }
}
