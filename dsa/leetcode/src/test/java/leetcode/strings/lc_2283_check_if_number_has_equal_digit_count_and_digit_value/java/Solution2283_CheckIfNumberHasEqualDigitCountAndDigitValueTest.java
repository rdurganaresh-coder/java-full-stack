package leetcode.strings.lc_2283_check_if_number_has_equal_digit_count_and_digit_value.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2283_CheckIfNumberHasEqualDigitCountAndDigitValue}.
 * Problem: Check if Number Has Equal Digit Count and Digit Value - https://leetcode.com/problems/check-if-number-has-equal-digit-count-and-digit-value/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2283_CheckIfNumberHasEqualDigitCountAndDigitValueTest {

    private final Solution2283_CheckIfNumberHasEqualDigitCountAndDigitValue solution = new Solution2283_CheckIfNumberHasEqualDigitCountAndDigitValue();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "1210"
        // Output: true
        String num = "1210";
        boolean expected = true;

        boolean actual = solution.digitCount(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "030"
        // Output: false
        String num = "030";
        boolean expected = false;

        boolean actual = solution.digitCount(num);

        assertEquals(expected, actual);
    }
}
