package leetcode.math_bits.lc_1295_find_numbers_with_even_number_of_digits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1}.
 * Problem: Find Numbers with Even Number of Digits - https://leetcode.com/problems/find-numbers-with-even-number-of-digits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1Test {

    private final Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1 solution = new Solution1295_FindNumbersWithEvenNumberOfDigits_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [12,345,2,6,7896]
        // Output: 2
        int[] nums = new int[]{12, 345, 2, 6, 7896};
        int expected = 2;

        int actual = solution.findNumbers(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [555,901,482,1771]
        // Output: 1
        int[] nums = new int[]{555, 901, 482, 1771};
        int expected = 1;

        int actual = solution.findNumbers(nums);

        assertEquals(expected, actual);
    }
}
