package leetcode.arrays.lc_1583_count_unhappy_friends.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1583_CountUnhappyFriends_Approach2}.
 * Problem: Count Unhappy Friends - https://leetcode.com/problems/count-unhappy-friends/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1583_CountUnhappyFriends_Approach2Test {

    private final Solution1583_CountUnhappyFriends_Approach2 solution = new Solution1583_CountUnhappyFriends_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, preferences = [[1, 2, 3], [3, 2, 0], [3, 1, 0], [1, 2, 0]], pairs = [[0, 1], [2, 3]]
        // Output: 2
        int n = 4;
        int[][] preferences = new int[][]{{1, 2, 3}, {3, 2, 0}, {3, 1, 0}, {1, 2, 0}};
        int[][] pairs = new int[][]{{0, 1}, {2, 3}};
        int expected = 2;

        int actual = solution.unhappyFriends(n, preferences, pairs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, preferences = [[1], [0]], pairs = [[1, 0]]
        // Output: 0
        int n = 2;
        int[][] preferences = new int[][]{{1}, {0}};
        int[][] pairs = new int[][]{{1, 0}};
        int expected = 0;

        int actual = solution.unhappyFriends(n, preferences, pairs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4, preferences = [[1, 3, 2], [2, 3, 0], [1, 3, 0], [0, 2, 1]], pairs = [[1, 3], [0, 2]]
        // Output: 4
        int n = 4;
        int[][] preferences = new int[][]{{1, 3, 2}, {2, 3, 0}, {1, 3, 0}, {0, 2, 1}};
        int[][] pairs = new int[][]{{1, 3}, {0, 2}};
        int expected = 4;

        int actual = solution.unhappyFriends(n, preferences, pairs);

        assertEquals(expected, actual);
    }
}
