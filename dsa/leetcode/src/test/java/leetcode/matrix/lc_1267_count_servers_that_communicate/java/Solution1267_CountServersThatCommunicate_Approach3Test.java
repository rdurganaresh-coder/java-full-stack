package leetcode.matrix.lc_1267_count_servers_that_communicate.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1267_CountServersThatCommunicate_Approach3}.
 * Problem: Count Servers that Communicate - https://leetcode.com/problems/count-servers-that-communicate/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1267_CountServersThatCommunicate_Approach3Test {

    private final Solution1267_CountServersThatCommunicate_Approach3 solution = new Solution1267_CountServersThatCommunicate_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,0],[0,1]]
        // Output: 0
        int[][] grid = new int[][]{{1, 0}, {0, 1}};
        int expected = 0;

        int actual = solution.countServers(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,0],[1,1]]
        // Output: 3
        int[][] grid = new int[][]{{1, 0}, {1, 1}};
        int expected = 3;

        int actual = solution.countServers(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,1,0,0],[0,0,1,0],[0,0,1,0],[0,0,0,1]]
        // Output: 4
        int[][] grid = new int[][]{{1, 1, 0, 0}, {0, 0, 1, 0}, {0, 0, 1, 0}, {0, 0, 0, 1}};
        int expected = 4;

        int actual = solution.countServers(grid);

        assertEquals(expected, actual);
    }
}
