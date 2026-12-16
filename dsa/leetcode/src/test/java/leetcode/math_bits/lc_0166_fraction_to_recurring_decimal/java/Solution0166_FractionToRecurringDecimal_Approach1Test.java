package leetcode.math_bits.lc_0166_fraction_to_recurring_decimal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0166_FractionToRecurringDecimal_Approach1}.
 * Problem: Fraction to Recurring Decimal - https://leetcode.com/problems/fraction-to-recurring-decimal/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0166_FractionToRecurringDecimal_Approach1Test {

    private final Solution0166_FractionToRecurringDecimal_Approach1 solution = new Solution0166_FractionToRecurringDecimal_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  numerator = 1, denominator = 2
        // Output: "0.5"
        int numerator = 1;
        int denominator = 2;
        String expected = "0.5";

        String actual = solution.fractionToDecimal(numerator, denominator);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  numerator = 2, denominator = 1
        // Output: "2"
        int numerator = 2;
        int denominator = 1;
        String expected = "2";

        String actual = solution.fractionToDecimal(numerator, denominator);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  numerator = 4, denominator = 333
        // Output: "0.(012)"
        int numerator = 4;
        int denominator = 333;
        String expected = "0.(012)";

        String actual = solution.fractionToDecimal(numerator, denominator);

        assertEquals(expected, actual);
    }
}
