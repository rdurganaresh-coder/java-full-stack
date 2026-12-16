package leetcode.strings.lc_2264_largest_3_same_digit_number_in_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2264_Largest3SameDigitNumberInString_Approach1}.
 * Problem: Largest 3-Same-Digit Number in String - https://leetcode.com/problems/largest-3-same-digit-number-in-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2264_Largest3SameDigitNumberInString_Approach1Test {

    private final Solution2264_Largest3SameDigitNumberInString_Approach1 solution = new Solution2264_Largest3SameDigitNumberInString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "6777133339"
        // Output: "777"
        String num = "6777133339";
        String expected = "777";

        String actual = solution.largestGoodInteger(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "2300019"
        // Output: "000"
        String num = "2300019";
        String expected = "000";

        String actual = solution.largestGoodInteger(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = "42352338"
        // Output: ""
        String num = "42352338";
        String expected = "";

        String actual = solution.largestGoodInteger(num);

        assertEquals(expected, actual);
    }
}
