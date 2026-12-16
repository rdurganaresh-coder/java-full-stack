package leetcode.trees.lc_1395_count_number_of_teams.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1395_CountNumberOfTeams_Approach1}.
 * Problem: Count Number of Teams - https://leetcode.com/problems/count-number-of-teams/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1395_CountNumberOfTeams_Approach1Test {

    private final Solution1395_CountNumberOfTeams_Approach1 solution = new Solution1395_CountNumberOfTeams_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rating = [2,5,3,4,1]
        // Output: 3
        int[] rating = new int[]{2, 5, 3, 4, 1};
        int expected = 3;

        int actual = solution.numTeams(rating);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rating = [2,1,3]
        // Output: 0
        int[] rating = new int[]{2, 1, 3};
        int expected = 0;

        int actual = solution.numTeams(rating);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  rating = [1,2,3,4]
        // Output: 4
        int[] rating = new int[]{1, 2, 3, 4};
        int expected = 4;

        int actual = solution.numTeams(rating);

        assertEquals(expected, actual);
    }
}
