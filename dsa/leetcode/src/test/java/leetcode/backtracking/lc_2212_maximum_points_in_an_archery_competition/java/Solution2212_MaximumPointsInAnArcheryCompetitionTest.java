package leetcode.backtracking.lc_2212_maximum_points_in_an_archery_competition.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2212_MaximumPointsInAnArcheryCompetition}.
 * Problem: Maximum Points in an Archery Competition - https://leetcode.com/problems/maximum-points-in-an-archery-competition/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2212_MaximumPointsInAnArcheryCompetitionTest {

    private final Solution2212_MaximumPointsInAnArcheryCompetition solution = new Solution2212_MaximumPointsInAnArcheryCompetition();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  numArrows = 9, aliceArrows = [1,1,0,1,0,0,2,1,0,1,2,0]
        // Output: [0,0,0,0,1,1,0,0,1,2,3,1]
        int numArrows = 9;
        int[] aliceArrows = new int[]{1, 1, 0, 1, 0, 0, 2, 1, 0, 1, 2, 0};
        int[] expected = new int[]{0, 0, 0, 0, 1, 1, 0, 0, 1, 2, 3, 1};

        int[] actual = solution.maximumBobPoints(numArrows, aliceArrows);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  numArrows = 3, aliceArrows = [0,0,1,0,0,0,0,0,0,0,0,2]
        // Output: [0,0,0,0,0,0,0,0,1,1,1,0]
        int numArrows = 3;
        int[] aliceArrows = new int[]{0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 2};
        int[] expected = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0};

        int[] actual = solution.maximumBobPoints(numArrows, aliceArrows);

        assertArrayEquals(expected, actual);
    }
}
