package leetcode.arrays.lc_2553_separate_the_digits_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2553_SeparateTheDigitsInAnArray_Approach2}.
 * Problem: Separate the Digits in an Array - https://leetcode.com/problems/separate-the-digits-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2553_SeparateTheDigitsInAnArray_Approach2Test {

    private final Solution2553_SeparateTheDigitsInAnArray_Approach2 solution = new Solution2553_SeparateTheDigitsInAnArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [13,25,83,77]
        // Output: [1,3,2,5,8,3,7,7]
        int[] nums = new int[]{13, 25, 83, 77};
        int[] expected = new int[]{1, 3, 2, 5, 8, 3, 7, 7};

        int[] actual = solution.separateDigits(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [7,1,3,9]
        // Output: [7,1,3,9]
        int[] nums = new int[]{7, 1, 3, 9};
        int[] expected = new int[]{7, 1, 3, 9};

        int[] actual = solution.separateDigits(nums);

        assertArrayEquals(expected, actual);
    }
}
