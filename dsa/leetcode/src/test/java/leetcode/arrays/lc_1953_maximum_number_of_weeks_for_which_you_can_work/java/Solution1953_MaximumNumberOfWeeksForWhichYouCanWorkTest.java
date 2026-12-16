package leetcode.arrays.lc_1953_maximum_number_of_weeks_for_which_you_can_work.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1953_MaximumNumberOfWeeksForWhichYouCanWork}.
 * Problem: Maximum Number of Weeks for Which You Can Work - https://leetcode.com/problems/maximum-number-of-weeks-for-which-you-can-work/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1953_MaximumNumberOfWeeksForWhichYouCanWorkTest {

    private final Solution1953_MaximumNumberOfWeeksForWhichYouCanWork solution = new Solution1953_MaximumNumberOfWeeksForWhichYouCanWork();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  milestones = [1,2,3]
        // Output: 6
        int[] milestones = new int[]{1, 2, 3};
        long expected = 6L;

        long actual = solution.numberOfWeeks(milestones);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  milestones = [5,2,1]
        // Output: 7
        int[] milestones = new int[]{5, 2, 1};
        long expected = 7L;

        long actual = solution.numberOfWeeks(milestones);

        assertEquals(expected, actual);
    }
}
