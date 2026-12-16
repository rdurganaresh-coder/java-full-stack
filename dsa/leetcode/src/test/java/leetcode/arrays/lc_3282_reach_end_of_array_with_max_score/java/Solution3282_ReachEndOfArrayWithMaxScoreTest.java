package leetcode.arrays.lc_3282_reach_end_of_array_with_max_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3282_ReachEndOfArrayWithMaxScore}.
 * Problem: Reach End of Array With Max Score - https://leetcode.com/problems/reach-end-of-array-with-max-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3282_ReachEndOfArrayWithMaxScoreTest {

    private final Solution3282_ReachEndOfArrayWithMaxScore solution = new Solution3282_ReachEndOfArrayWithMaxScore();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,1,5]
        // Output: 7
        List<Integer> nums = new ArrayList<>(List.of(1, 3, 1, 5));
        long expected = 7L;

        long actual = solution.findMaximumScore(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,3,1,3,2]
        // Output: 16
        List<Integer> nums = new ArrayList<>(List.of(4, 3, 1, 3, 2));
        long expected = 16L;

        long actual = solution.findMaximumScore(nums);

        assertEquals(expected, actual);
    }
}
