package leetcode.math_bits.lc_1742_maximum_number_of_balls_in_a_box.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1742_MaximumNumberOfBallsInABox}.
 * Problem: Maximum Number of Balls in a Box - https://leetcode.com/problems/maximum-number-of-balls-in-a-box/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1742_MaximumNumberOfBallsInABoxTest {

    private final Solution1742_MaximumNumberOfBallsInABox solution = new Solution1742_MaximumNumberOfBallsInABox();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  lowLimit = 1, highLimit = 10
        // Output: 2
        int lowLimit = 1;
        int highLimit = 10;
        int expected = 2;

        int actual = solution.countBalls(lowLimit, highLimit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  lowLimit = 5, highLimit = 15
        // Output: 2
        int lowLimit = 5;
        int highLimit = 15;
        int expected = 2;

        int actual = solution.countBalls(lowLimit, highLimit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  lowLimit = 19, highLimit = 28
        // Output: 2
        int lowLimit = 19;
        int highLimit = 28;
        int expected = 2;

        int actual = solution.countBalls(lowLimit, highLimit);

        assertEquals(expected, actual);
    }
}
