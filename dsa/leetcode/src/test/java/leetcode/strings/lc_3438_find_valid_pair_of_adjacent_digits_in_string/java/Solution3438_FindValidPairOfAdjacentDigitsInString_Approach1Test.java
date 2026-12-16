package leetcode.strings.lc_3438_find_valid_pair_of_adjacent_digits_in_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1}.
 * Problem: Find Valid Pair of Adjacent Digits in String - https://leetcode.com/problems/find-valid-pair-of-adjacent-digits-in-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1Test {

    private final Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1 solution = new Solution3438_FindValidPairOfAdjacentDigitsInString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "2523533"
        // Output: "23"
        String s = "2523533";
        String expected = "23";

        String actual = solution.findValidPair(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "221"
        // Output: "21"
        String s = "221";
        String expected = "21";

        String actual = solution.findValidPair(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "22"
        // Output: ""
        String s = "22";
        String expected = "";

        String actual = solution.findValidPair(s);

        assertEquals(expected, actual);
    }
}
