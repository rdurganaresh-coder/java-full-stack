package leetcode.binary_search.lc_3281_maximize_score_of_numbers_in_ranges.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3281_MaximizeScoreOfNumbersInRanges}.
 * Problem: Maximize Score of Numbers in Ranges - https://leetcode.com/problems/maximize-score-of-numbers-in-ranges/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3281_MaximizeScoreOfNumbersInRangesTest {

    private final Solution3281_MaximizeScoreOfNumbersInRanges solution = new Solution3281_MaximizeScoreOfNumbersInRanges();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  start = [6,0,3], d = 2
        // Output: 4
        int[] start = new int[]{6, 0, 3};
        int d = 2;
        int expected = 4;

        int actual = solution.maxPossibleScore(start, d);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  start = [2,6,13,13], d = 5
        // Output: 5
        int[] start = new int[]{2, 6, 13, 13};
        int d = 5;
        int expected = 5;

        int actual = solution.maxPossibleScore(start, d);

        assertEquals(expected, actual);
    }
}
