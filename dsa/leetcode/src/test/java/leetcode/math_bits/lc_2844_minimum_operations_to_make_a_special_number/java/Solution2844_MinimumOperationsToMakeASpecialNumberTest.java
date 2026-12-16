package leetcode.math_bits.lc_2844_minimum_operations_to_make_a_special_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2844_MinimumOperationsToMakeASpecialNumber}.
 * Problem: Minimum Operations to Make a Special Number - https://leetcode.com/problems/minimum-operations-to-make-a-special-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2844_MinimumOperationsToMakeASpecialNumberTest {

    private final Solution2844_MinimumOperationsToMakeASpecialNumber solution = new Solution2844_MinimumOperationsToMakeASpecialNumber();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "2245047"
        // Output: 2
        String num = "2245047";
        int expected = 2;

        int actual = solution.minimumOperations(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "2908305"
        // Output: 3
        String num = "2908305";
        int expected = 3;

        int actual = solution.minimumOperations(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = "10"
        // Output: 1
        String num = "10";
        int expected = 1;

        int actual = solution.minimumOperations(num);

        assertEquals(expected, actual);
    }
}
