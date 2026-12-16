package leetcode.binary_search.lc_2358_maximum_number_of_groups_entering_a_competition.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2358_MaximumNumberOfGroupsEnteringACompetition}.
 * Problem: Maximum Number of Groups Entering a Competition - https://leetcode.com/problems/maximum-number-of-groups-entering-a-competition/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2358_MaximumNumberOfGroupsEnteringACompetitionTest {

    private final Solution2358_MaximumNumberOfGroupsEnteringACompetition solution = new Solution2358_MaximumNumberOfGroupsEnteringACompetition();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grades = [10,6,12,7,3,5]
        // Output: 3
        int[] grades = new int[]{10, 6, 12, 7, 3, 5};
        int expected = 3;

        int actual = solution.maximumGroups(grades);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grades = [8,8]
        // Output: 1
        int[] grades = new int[]{8, 8};
        int expected = 1;

        int actual = solution.maximumGroups(grades);

        assertEquals(expected, actual);
    }
}
