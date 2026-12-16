package leetcode.math_bits.lc_1904_the_number_of_full_rounds_you_have_played.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1904_TheNumberOfFullRoundsYouHavePlayed}.
 * Problem: The Number of Full Rounds You Have Played - https://leetcode.com/problems/the-number-of-full-rounds-you-have-played/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1904_TheNumberOfFullRoundsYouHavePlayedTest {

    private final Solution1904_TheNumberOfFullRoundsYouHavePlayed solution = new Solution1904_TheNumberOfFullRoundsYouHavePlayed();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  loginTime = "09:31", logoutTime = "10:14"
        // Output: 1
        String loginTime = "09:31";
        String logoutTime = "10:14";
        int expected = 1;

        int actual = solution.numberOfRounds(loginTime, logoutTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  loginTime = "21:30", logoutTime = "03:00"
        // Output: 22
        String loginTime = "21:30";
        String logoutTime = "03:00";
        int expected = 22;

        int actual = solution.numberOfRounds(loginTime, logoutTime);

        assertEquals(expected, actual);
    }
}
