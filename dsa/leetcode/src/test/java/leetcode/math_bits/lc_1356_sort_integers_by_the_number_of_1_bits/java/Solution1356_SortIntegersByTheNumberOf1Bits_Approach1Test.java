package leetcode.math_bits.lc_1356_sort_integers_by_the_number_of_1_bits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1356_SortIntegersByTheNumberOf1Bits_Approach1}.
 * Problem: Sort Integers by The Number of 1 Bits - https://leetcode.com/problems/sort-integers-by-the-number-of-1-bits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1356_SortIntegersByTheNumberOf1Bits_Approach1Test {

    private final Solution1356_SortIntegersByTheNumberOf1Bits_Approach1 solution = new Solution1356_SortIntegersByTheNumberOf1Bits_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [0,1,2,3,4,5,6,7,8]
        // Output: [0,1,2,4,8,3,5,6,7]
        int[] arr = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8};
        int[] expected = new int[]{0, 1, 2, 4, 8, 3, 5, 6, 7};

        int[] actual = solution.sortByBits(arr);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1024,512,256,128,64,32,16,8,4,2,1]
        // Output: [1,2,4,8,16,32,64,128,256,512,1024]
        int[] arr = new int[]{1024, 512, 256, 128, 64, 32, 16, 8, 4, 2, 1};
        int[] expected = new int[]{1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024};

        int[] actual = solution.sortByBits(arr);

        assertArrayEquals(expected, actual);
    }
}
