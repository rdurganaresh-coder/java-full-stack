package leetcode.math_bits.lc_3027_find_the_number_of_ways_to_place_people_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2}.
 * Problem: Find the Number of Ways to Place People II - https://leetcode.com/problems/find-the-number-of-ways-to-place-people-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2Test {

    private final Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2 solution = new Solution3027_FindTheNumberOfWaysToPlacePeopleIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[1,1],[2,2],[3,3]]
        // Output: 0
        int[][] points = new int[][]{{1, 1}, {2, 2}, {3, 3}};
        int expected = 0;

        int actual = solution.numberOfPairs(points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[6,2],[4,4],[2,6]]
        // Output: 2
        int[][] points = new int[][]{{6, 2}, {4, 4}, {2, 6}};
        int expected = 2;

        int actual = solution.numberOfPairs(points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  points = [[3,1],[1,3],[1,1]]
        // Output: 2
        int[][] points = new int[][]{{3, 1}, {1, 3}, {1, 1}};
        int expected = 2;

        int actual = solution.numberOfPairs(points);

        assertEquals(expected, actual);
    }
}
