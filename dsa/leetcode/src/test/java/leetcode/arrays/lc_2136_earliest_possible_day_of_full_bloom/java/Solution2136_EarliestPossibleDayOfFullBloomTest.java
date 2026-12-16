package leetcode.arrays.lc_2136_earliest_possible_day_of_full_bloom.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2136_EarliestPossibleDayOfFullBloom}.
 * Problem: Earliest Possible Day of Full Bloom - https://leetcode.com/problems/earliest-possible-day-of-full-bloom/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution2136_EarliestPossibleDayOfFullBloomTest {

    private final Solution2136_EarliestPossibleDayOfFullBloom solution = new Solution2136_EarliestPossibleDayOfFullBloom();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  plantTime = [1,4,3], growTime = [2,3,1]
        // Output: 9
        int[] plantTime = new int[]{1, 4, 3};
        int[] growTime = new int[]{2, 3, 1};
        int expected = 9;

        int actual = solution.earliestFullBloom(plantTime, growTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  plantTime = [1,2,3,2], growTime = [2,1,2,1]
        // Output: 9
        int[] plantTime = new int[]{1, 2, 3, 2};
        int[] growTime = new int[]{2, 1, 2, 1};
        int expected = 9;

        int actual = solution.earliestFullBloom(plantTime, growTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  plantTime = [1], growTime = [1]
        // Output: 2
        int[] plantTime = new int[]{1};
        int[] growTime = new int[]{1};
        int expected = 2;

        int actual = solution.earliestFullBloom(plantTime, growTime);

        assertEquals(expected, actual);
    }
}
