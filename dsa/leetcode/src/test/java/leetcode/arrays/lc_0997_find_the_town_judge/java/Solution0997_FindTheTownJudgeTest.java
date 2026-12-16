package leetcode.arrays.lc_0997_find_the_town_judge.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0997_FindTheTownJudge}.
 * Problem: Find the Town Judge - https://leetcode.com/problems/find-the-town-judge/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0997_FindTheTownJudgeTest {

    private final Solution0997_FindTheTownJudge solution = new Solution0997_FindTheTownJudge();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, trust = [[1,2]]
        // Output: 2
        int n = 2;
        int[][] trust = new int[][]{{1, 2}};
        int expected = 2;

        int actual = solution.findJudge(n, trust);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, trust = [[1,3],[2,3]]
        // Output: 3
        int n = 3;
        int[][] trust = new int[][]{{1, 3}, {2, 3}};
        int expected = 3;

        int actual = solution.findJudge(n, trust);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3, trust = [[1,3],[2,3],[3,1]]
        // Output: -1
        int n = 3;
        int[][] trust = new int[][]{{1, 3}, {2, 3}, {3, 1}};
        int expected = -1;

        int actual = solution.findJudge(n, trust);

        assertEquals(expected, actual);
    }
}
