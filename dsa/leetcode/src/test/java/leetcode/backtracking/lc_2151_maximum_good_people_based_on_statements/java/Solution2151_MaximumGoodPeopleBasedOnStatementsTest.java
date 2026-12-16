package leetcode.backtracking.lc_2151_maximum_good_people_based_on_statements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2151_MaximumGoodPeopleBasedOnStatements}.
 * Problem: Maximum Good People Based on Statements - https://leetcode.com/problems/maximum-good-people-based-on-statements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2151_MaximumGoodPeopleBasedOnStatementsTest {

    private final Solution2151_MaximumGoodPeopleBasedOnStatements solution = new Solution2151_MaximumGoodPeopleBasedOnStatements();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  statements = [[2,1,2],[1,2,2],[2,0,2]]
        // Output: 2
        int[][] statements = new int[][]{{2, 1, 2}, {1, 2, 2}, {2, 0, 2}};
        int expected = 2;

        int actual = solution.maximumGood(statements);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  statements = [[2,0],[0,2]]
        // Output: 1
        int[][] statements = new int[][]{{2, 0}, {0, 2}};
        int expected = 1;

        int actual = solution.maximumGood(statements);

        assertEquals(expected, actual);
    }
}
