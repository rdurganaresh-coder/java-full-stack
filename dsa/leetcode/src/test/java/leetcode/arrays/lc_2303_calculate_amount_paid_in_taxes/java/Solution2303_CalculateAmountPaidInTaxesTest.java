package leetcode.arrays.lc_2303_calculate_amount_paid_in_taxes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2303_CalculateAmountPaidInTaxes}.
 * Problem: Calculate Amount Paid in Taxes - https://leetcode.com/problems/calculate-amount-paid-in-taxes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2303_CalculateAmountPaidInTaxesTest {

    private final Solution2303_CalculateAmountPaidInTaxes solution = new Solution2303_CalculateAmountPaidInTaxes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  brackets = [[3,50],[7,10],[12,25]], income = 10
        // Output: 2.65000
        int[][] brackets = new int[][]{{3, 50}, {7, 10}, {12, 25}};
        int income = 10;
        double expected = 2.65;

        double actual = solution.calculateTax(brackets, income);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  brackets = [[1,0],[4,25],[5,50]], income = 2
        // Output: 0.25000
        int[][] brackets = new int[][]{{1, 0}, {4, 25}, {5, 50}};
        int income = 2;
        double expected = 0.25;

        double actual = solution.calculateTax(brackets, income);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  brackets = [[2,50]], income = 0
        // Output: 0.00000
        int[][] brackets = new int[][]{{2, 50}};
        int income = 0;
        double expected = 0.0;

        double actual = solution.calculateTax(brackets, income);

        assertEquals(expected, actual, 1e-5);
    }
}
