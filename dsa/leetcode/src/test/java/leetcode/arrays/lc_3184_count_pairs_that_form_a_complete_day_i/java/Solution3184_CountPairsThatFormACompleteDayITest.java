package leetcode.arrays.lc_3184_count_pairs_that_form_a_complete_day_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3184_CountPairsThatFormACompleteDayI}.
 * Problem: Count Pairs That Form a Complete Day I - https://leetcode.com/problems/count-pairs-that-form-a-complete-day-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3184_CountPairsThatFormACompleteDayITest {

    private final Solution3184_CountPairsThatFormACompleteDayI solution = new Solution3184_CountPairsThatFormACompleteDayI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  hours = [12,12,30,24,24]
        // Output: 2
        int[] hours = new int[]{12, 12, 30, 24, 24};
        int expected = 2;

        int actual = solution.countCompleteDayPairs(hours);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  hours = [72,48,24,3]
        // Output: 3
        int[] hours = new int[]{72, 48, 24, 3};
        int expected = 3;

        int actual = solution.countCompleteDayPairs(hours);

        assertEquals(expected, actual);
    }
}
