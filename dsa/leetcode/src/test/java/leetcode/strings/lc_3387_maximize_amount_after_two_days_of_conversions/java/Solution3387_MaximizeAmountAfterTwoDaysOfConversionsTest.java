package leetcode.strings.lc_3387_maximize_amount_after_two_days_of_conversions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3387_MaximizeAmountAfterTwoDaysOfConversions}.
 * Problem: Maximize Amount After Two Days of Conversions - https://leetcode.com/problems/maximize-amount-after-two-days-of-conversions/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3387_MaximizeAmountAfterTwoDaysOfConversionsTest {

    private final Solution3387_MaximizeAmountAfterTwoDaysOfConversions solution = new Solution3387_MaximizeAmountAfterTwoDaysOfConversions();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  initialCurrency = "EUR", pairs1 = [["EUR","USD"],["USD","JPY"]], rates1 = [2.0,3.0], pairs2 = [["JPY","USD"],["USD","CHF"],["CHF","EUR"]], rates2 = [4.0,5.0,6.0]
        // Output: 720.00000
        String initialCurrency = "EUR";
        List<List<String>> pairs1 = new ArrayList<>(List.of(List.of("EUR", "USD"), List.of("USD", "JPY")));
        double[] rates1 = new double[]{2.0, 3.0};
        List<List<String>> pairs2 = new ArrayList<>(List.of(List.of("JPY", "USD"), List.of("USD", "CHF"), List.of("CHF", "EUR")));
        double[] rates2 = new double[]{4.0, 5.0, 6.0};
        double expected = 720.0;

        double actual = solution.maxAmount(initialCurrency, pairs1, rates1, pairs2, rates2);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  initialCurrency = "NGN", pairs1 = [["NGN","EUR"]], rates1 = [9.0], pairs2 = [["NGN","EUR"]], rates2 = [6.0]
        // Output: 1.50000
        String initialCurrency = "NGN";
        List<List<String>> pairs1 = new ArrayList<>(List.of(List.of("NGN", "EUR")));
        double[] rates1 = new double[]{9.0};
        List<List<String>> pairs2 = new ArrayList<>(List.of(List.of("NGN", "EUR")));
        double[] rates2 = new double[]{6.0};
        double expected = 1.5;

        double actual = solution.maxAmount(initialCurrency, pairs1, rates1, pairs2, rates2);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  initialCurrency = "USD", pairs1 = [["USD","EUR"]], rates1 = [1.0], pairs2 = [["EUR","JPY"]], rates2 = [10.0]
        // Output: 1.00000
        String initialCurrency = "USD";
        List<List<String>> pairs1 = new ArrayList<>(List.of(List.of("USD", "EUR")));
        double[] rates1 = new double[]{1.0};
        List<List<String>> pairs2 = new ArrayList<>(List.of(List.of("EUR", "JPY")));
        double[] rates2 = new double[]{10.0};
        double expected = 1.0;

        double actual = solution.maxAmount(initialCurrency, pairs1, rates1, pairs2, rates2);

        assertEquals(expected, actual, 1e-5);
    }
}
