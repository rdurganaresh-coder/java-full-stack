package leetcode.arrays.lc_3185_count_pairs_that_form_a_complete_day_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3185_CountPairsThatFormACompleteDayIi}.
 * Problem: Count Pairs That Form a Complete Day II - https://leetcode.com/problems/count-pairs-that-form-a-complete-day-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3185_CountPairsThatFormACompleteDayIiTest {

    private final Solution3185_CountPairsThatFormACompleteDayIi solution = new Solution3185_CountPairsThatFormACompleteDayIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  hours = [12,12,30,24,24]
        // Output: 2
        int[] hours = new int[]{12, 12, 30, 24, 24};
        long expected = 2L;

        long actual = solution.countCompleteDayPairs(hours);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  hours = [72,48,24,3]
        // Output: 3
        int[] hours = new int[]{72, 48, 24, 3};
        long expected = 3L;

        long actual = solution.countCompleteDayPairs(hours);

        assertEquals(expected, actual);
    }
}
