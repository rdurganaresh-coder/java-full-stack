package leetcode.strings.lc_0299_bulls_and_cows.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0299_BullsAndCows}.
 * Problem: Bulls and Cows - https://leetcode.com/problems/bulls-and-cows/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0299_BullsAndCowsTest {

    private final Solution0299_BullsAndCows solution = new Solution0299_BullsAndCows();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  secret = "1807", guess = "7810"
        // Output: "1A3B"
        String secret = "1807";
        String guess = "7810";
        String expected = "1A3B";

        String actual = solution.getHint(secret, guess);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  secret = "1123", guess = "0111"
        // Output: "1A1B"
        String secret = "1123";
        String guess = "0111";
        String expected = "1A1B";

        String actual = solution.getHint(secret, guess);

        assertEquals(expected, actual);
    }
}
