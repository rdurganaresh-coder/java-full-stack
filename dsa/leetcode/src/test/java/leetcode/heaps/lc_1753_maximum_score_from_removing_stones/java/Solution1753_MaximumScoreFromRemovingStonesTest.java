package leetcode.heaps.lc_1753_maximum_score_from_removing_stones.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1753_MaximumScoreFromRemovingStones}.
 * Problem: Maximum Score From Removing Stones - https://leetcode.com/problems/maximum-score-from-removing-stones/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1753_MaximumScoreFromRemovingStonesTest {

    private final Solution1753_MaximumScoreFromRemovingStones solution = new Solution1753_MaximumScoreFromRemovingStones();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = 2, b = 4, c = 6
        // Output: 6
        int a = 2;
        int b = 4;
        int c = 6;
        int expected = 6;

        int actual = solution.maximumScore(a, b, c);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = 4, b = 4, c = 6
        // Output: 7
        int a = 4;
        int b = 4;
        int c = 6;
        int expected = 7;

        int actual = solution.maximumScore(a, b, c);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  a = 1, b = 8, c = 8
        // Output: 8
        int a = 1;
        int b = 8;
        int c = 8;
        int expected = 8;

        int actual = solution.maximumScore(a, b, c);

        assertEquals(expected, actual);
    }
}
