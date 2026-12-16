package leetcode.strings.lc_1694_reformat_phone_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1694_ReformatPhoneNumber}.
 * Problem: Reformat Phone Number - https://leetcode.com/problems/reformat-phone-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1694_ReformatPhoneNumberTest {

    private final Solution1694_ReformatPhoneNumber solution = new Solution1694_ReformatPhoneNumber();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  number = "1-23-45 6"
        // Output: "123-456"
        String number = "1-23-45 6";
        String expected = "123-456";

        String actual = solution.reformatNumber(number);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  number = "123 4-567"
        // Output: "123-45-67"
        String number = "123 4-567";
        String expected = "123-45-67";

        String actual = solution.reformatNumber(number);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  number = "123 4-5678"
        // Output: "123-456-78"
        String number = "123 4-5678";
        String expected = "123-456-78";

        String actual = solution.reformatNumber(number);

        assertEquals(expected, actual);
    }
}
