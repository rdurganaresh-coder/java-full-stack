package leetcode.dp.lc_1467_probability_of_a_two_boxes_having_the_same_number_of_distinct.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1}.
 * Problem: Probability of a Two Boxes Having The Same Number of Distinct Balls - https://leetcode.com/problems/probability-of-a-two-boxes-having-the-same-number-of-distinct-balls/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1Test {

    private final Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1 solution = new Solution1467_ProbabilityOfATwoBoxesHavingTheSameNumberOfDistinctBalls_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  balls = [1,1]
        // Output: 1.00000
        int[] balls = new int[]{1, 1};
        double expected = 1.0;

        double actual = solution.getProbability(balls);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  balls = [2,1,1]
        // Output: 0.66667
        int[] balls = new int[]{2, 1, 1};
        double expected = 0.66667;

        double actual = solution.getProbability(balls);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  balls = [1,2,1,2]
        // Output: 0.60000
        int[] balls = new int[]{1, 2, 1, 2};
        double expected = 0.6;

        double actual = solution.getProbability(balls);

        assertEquals(expected, actual, 1e-5);
    }
}
