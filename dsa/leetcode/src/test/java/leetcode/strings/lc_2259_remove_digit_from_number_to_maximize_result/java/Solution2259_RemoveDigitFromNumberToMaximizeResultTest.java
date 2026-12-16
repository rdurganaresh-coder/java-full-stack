package leetcode.strings.lc_2259_remove_digit_from_number_to_maximize_result.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2259_RemoveDigitFromNumberToMaximizeResult}.
 * Problem: Remove Digit From Number to Maximize Result - https://leetcode.com/problems/remove-digit-from-number-to-maximize-result/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2259_RemoveDigitFromNumberToMaximizeResultTest {

    private final Solution2259_RemoveDigitFromNumberToMaximizeResult solution = new Solution2259_RemoveDigitFromNumberToMaximizeResult();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  number = "123", digit = "3"
        // Output: "12"
        String number = "123";
        char digit = '3';
        String expected = "12";

        String actual = solution.removeDigit(number, digit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  number = "1231", digit = "1"
        // Output: "231"
        String number = "1231";
        char digit = '1';
        String expected = "231";

        String actual = solution.removeDigit(number, digit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  number = "551", digit = "5"
        // Output: "51"
        String number = "551";
        char digit = '5';
        String expected = "51";

        String actual = solution.removeDigit(number, digit);

        assertEquals(expected, actual);
    }
}
