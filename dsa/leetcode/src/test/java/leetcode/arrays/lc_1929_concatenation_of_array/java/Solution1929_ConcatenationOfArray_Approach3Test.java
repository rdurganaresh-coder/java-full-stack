package leetcode.arrays.lc_1929_concatenation_of_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1929_ConcatenationOfArray_Approach3}.
 * Problem: Concatenation of Array - https://leetcode.com/problems/concatenation-of-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1929_ConcatenationOfArray_Approach3Test {

    private final Solution1929_ConcatenationOfArray_Approach3 solution = new Solution1929_ConcatenationOfArray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,1]
        // Output: [1,2,1,1,2,1]
        int[] nums = new int[]{1, 2, 1};
        int[] expected = new int[]{1, 2, 1, 1, 2, 1};

        int[] actual = solution.getConcatenation(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3,2,1]
        // Output: [1,3,2,1,1,3,2,1]
        int[] nums = new int[]{1, 3, 2, 1};
        int[] expected = new int[]{1, 3, 2, 1, 1, 3, 2, 1};

        int[] actual = solution.getConcatenation(nums);

        assertArrayEquals(expected, actual);
    }
}
