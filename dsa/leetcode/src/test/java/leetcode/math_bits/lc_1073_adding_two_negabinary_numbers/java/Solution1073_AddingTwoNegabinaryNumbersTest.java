package leetcode.math_bits.lc_1073_adding_two_negabinary_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1073_AddingTwoNegabinaryNumbers}.
 * Problem: Adding Two Negabinary Numbers - https://leetcode.com/problems/adding-two-negabinary-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1073_AddingTwoNegabinaryNumbersTest {

    private final Solution1073_AddingTwoNegabinaryNumbers solution = new Solution1073_AddingTwoNegabinaryNumbers();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr1 = [1,1,1,1,1], arr2 = [1,0,1]
        // Output: [1,0,0,0,0]
        int[] arr1 = new int[]{1, 1, 1, 1, 1};
        int[] arr2 = new int[]{1, 0, 1};
        int[] expected = new int[]{1, 0, 0, 0, 0};

        int[] actual = solution.addNegabinary(arr1, arr2);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr1 = [0], arr2 = [0]
        // Output: [0]
        int[] arr1 = new int[]{0};
        int[] arr2 = new int[]{0};
        int[] expected = new int[]{0};

        int[] actual = solution.addNegabinary(arr1, arr2);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr1 = [0], arr2 = [1]
        // Output: [1]
        int[] arr1 = new int[]{0};
        int[] arr2 = new int[]{1};
        int[] expected = new int[]{1};

        int[] actual = solution.addNegabinary(arr1, arr2);

        assertArrayEquals(expected, actual);
    }
}
