package leetcode.strings.lc_1189_maximum_number_of_balloons.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1189_MaximumNumberOfBalloons_Approach3}.
 * Problem: Maximum Number of Balloons - https://leetcode.com/problems/maximum-number-of-balloons/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1189_MaximumNumberOfBalloons_Approach3Test {

    private final Solution1189_MaximumNumberOfBalloons_Approach3 solution = new Solution1189_MaximumNumberOfBalloons_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  text = "nlaebolko"
        // Output: 1
        String text = "nlaebolko";
        int expected = 1;

        int actual = solution.maxNumberOfBalloons(text);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  text = "loonbalxballpoon"
        // Output: 2
        String text = "loonbalxballpoon";
        int expected = 2;

        int actual = solution.maxNumberOfBalloons(text);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  text = "leetcode"
        // Output: 0
        String text = "leetcode";
        int expected = 0;

        int actual = solution.maxNumberOfBalloons(text);

        assertEquals(expected, actual);
    }
}
