package leetcode.matrix.lc_0864_shortest_path_to_get_all_keys.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0864_ShortestPathToGetAllKeys_Approach1}.
 * Problem: Shortest Path to Get All Keys - https://leetcode.com/problems/shortest-path-to-get-all-keys/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0864_ShortestPathToGetAllKeys_Approach1Test {

    private final Solution0864_ShortestPathToGetAllKeys_Approach1 solution = new Solution0864_ShortestPathToGetAllKeys_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = ["@.a..","###.#","b.A.B"]
        // Output: 8
        String[] grid = new String[]{"@.a..", "###.#", "b.A.B"};
        int expected = 8;

        int actual = solution.shortestPathAllKeys(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = ["@..aA","..B#.","....b"]
        // Output: 6
        String[] grid = new String[]{"@..aA", "..B#.", "....b"};
        int expected = 6;

        int actual = solution.shortestPathAllKeys(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = ["@Aa"]
        // Output: -1
        String[] grid = new String[]{"@Aa"};
        int expected = -1;

        int actual = solution.shortestPathAllKeys(grid);

        assertEquals(expected, actual);
    }
}
