package leetcode.dp.lc_2827_number_of_beautiful_integers_in_the_range.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2827_NumberOfBeautifulIntegersInTheRange_Approach2}.
 * Problem: Number of Beautiful Integers in the Range - https://leetcode.com/problems/number-of-beautiful-integers-in-the-range/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2827_NumberOfBeautifulIntegersInTheRange_Approach2Test {

    private final Solution2827_NumberOfBeautifulIntegersInTheRange_Approach2 solution = new Solution2827_NumberOfBeautifulIntegersInTheRange_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  low = 10, high = 20, k = 3
        // Output: 2
        int low = 10;
        int high = 20;
        int k = 3;
        int expected = 2;

        int actual = solution.numberOfBeautifulIntegers(low, high, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  low = 1, high = 10, k = 1
        // Output: 1
        int low = 1;
        int high = 10;
        int k = 1;
        int expected = 1;

        int actual = solution.numberOfBeautifulIntegers(low, high, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  low = 5, high = 5, k = 2
        // Output: 0
        int low = 5;
        int high = 5;
        int k = 2;
        int expected = 0;

        int actual = solution.numberOfBeautifulIntegers(low, high, k);

        assertEquals(expected, actual);
    }
}
