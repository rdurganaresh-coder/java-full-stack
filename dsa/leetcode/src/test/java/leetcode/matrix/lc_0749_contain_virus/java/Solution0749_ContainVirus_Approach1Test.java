package leetcode.matrix.lc_0749_contain_virus.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0749_ContainVirus_Approach1}.
 * Problem: Contain Virus - https://leetcode.com/problems/contain-virus/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0749_ContainVirus_Approach1Test {

    private final Solution0749_ContainVirus_Approach1 solution = new Solution0749_ContainVirus_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  isInfected = [[0,1,0,0,0,0,0,1],[0,1,0,0,0,0,0,1],[0,0,0,0,0,0,0,1],[0,0,0,0,0,0,0,0]]
        // Output: 10
        int[][] isIn = new int[][]{{0, 1, 0, 0, 0, 0, 0, 1}, {0, 1, 0, 0, 0, 0, 0, 1}, {0, 0, 0, 0, 0, 0, 0, 1}, {0, 0, 0, 0, 0, 0, 0, 0}};
        int expected = 10;

        int actual = solution.containVirus(isIn);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  isInfected = [[1,1,1],[1,0,1],[1,1,1]]
        // Output: 4
        int[][] isIn = new int[][]{{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        int expected = 4;

        int actual = solution.containVirus(isIn);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  isInfected = [[1,1,1,0,0,0,0,0,0],[1,0,1,0,1,1,1,1,1],[1,1,1,0,0,0,0,0,0]]
        // Output: 13
        int[][] isIn = new int[][]{{1, 1, 1, 0, 0, 0, 0, 0, 0}, {1, 0, 1, 0, 1, 1, 1, 1, 1}, {1, 1, 1, 0, 0, 0, 0, 0, 0}};
        int expected = 13;

        int actual = solution.containVirus(isIn);

        assertEquals(expected, actual);
    }
}
