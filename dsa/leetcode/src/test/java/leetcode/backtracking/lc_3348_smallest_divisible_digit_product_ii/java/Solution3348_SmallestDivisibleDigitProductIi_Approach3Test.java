package leetcode.backtracking.lc_3348_smallest_divisible_digit_product_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3348_SmallestDivisibleDigitProductIi_Approach3}.
 * Problem: Smallest Divisible Digit Product II - https://leetcode.com/problems/smallest-divisible-digit-product-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3348_SmallestDivisibleDigitProductIi_Approach3Test {

    private final Solution3348_SmallestDivisibleDigitProductIi_Approach3 solution = new Solution3348_SmallestDivisibleDigitProductIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "1234", t = 256
        // Output: "1488"
        String num = "1234";
        long t = 256L;
        String expected = "1488";

        String actual = solution.smallestNumber(num, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "12355", t = 50
        // Output: "12355"
        String num = "12355";
        long t = 50L;
        String expected = "12355";

        String actual = solution.smallestNumber(num, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = "11111", t = 26
        // Output: "-1"
        String num = "11111";
        long t = 26L;
        String expected = "-1";

        String actual = solution.smallestNumber(num, t);

        assertEquals(expected, actual);
    }
}
