package leetcode.math_bits.lc_3309_maximum_possible_number_by_binary_concatenation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3309_MaximumPossibleNumberByBinaryConcatenation}.
 * Problem: Maximum Possible Number by Binary Concatenation - https://leetcode.com/problems/maximum-possible-number-by-binary-concatenation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3309_MaximumPossibleNumberByBinaryConcatenationTest {

    private final Solution3309_MaximumPossibleNumberByBinaryConcatenation solution = new Solution3309_MaximumPossibleNumberByBinaryConcatenation();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3]
        // Output: 30
        int[] nums = new int[]{1, 2, 3};
        int expected = 30;

        int actual = solution.maxGoodNumber(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,8,16]
        // Output: 1296
        int[] nums = new int[]{2, 8, 16};
        int expected = 1296;

        int actual = solution.maxGoodNumber(nums);

        assertEquals(expected, actual);
    }
}
