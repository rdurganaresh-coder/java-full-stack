package leetcode.arrays.lc_0554_brick_wall.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0554_BrickWall}.
 * Problem: Brick Wall - https://leetcode.com/problems/brick-wall/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0554_BrickWallTest {

    private final Solution0554_BrickWall solution = new Solution0554_BrickWall();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  wall = [[1,2,2,1],[3,1,2],[1,3,2],[2,4],[3,1,2],[1,3,1,1]]
        // Output: 2
        List<List<Integer>> wall = new ArrayList<>(List.of(List.of(1, 2, 2, 1), List.of(3, 1, 2), List.of(1, 3, 2), List.of(2, 4), List.of(3, 1, 2), List.of(1, 3, 1, 1)));
        int expected = 2;

        int actual = solution.leastBricks(wall);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  wall = [[1],[1],[1]]
        // Output: 3
        List<List<Integer>> wall = new ArrayList<>(List.of(List.of(1), List.of(1), List.of(1)));
        int expected = 3;

        int actual = solution.leastBricks(wall);

        assertEquals(expected, actual);
    }
}
