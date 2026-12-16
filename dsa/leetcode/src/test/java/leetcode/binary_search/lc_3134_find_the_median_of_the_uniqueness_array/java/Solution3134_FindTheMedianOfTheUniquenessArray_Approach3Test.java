package leetcode.binary_search.lc_3134_find_the_median_of_the_uniqueness_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3134_FindTheMedianOfTheUniquenessArray_Approach3}.
 * Problem: Find the Median of the Uniqueness Array - https://leetcode.com/problems/find-the-median-of-the-uniqueness-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3134_FindTheMedianOfTheUniquenessArray_Approach3Test {

    private final Solution3134_FindTheMedianOfTheUniquenessArray_Approach3 solution = new Solution3134_FindTheMedianOfTheUniquenessArray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3]
        // Output: 1
        int[] nums = new int[]{1, 2, 3};
        int expected = 1;

        int actual = solution.medianOfUniquenessArray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,4,3,4,5]
        // Output: 2
        int[] nums = new int[]{3, 4, 3, 4, 5};
        int expected = 2;

        int actual = solution.medianOfUniquenessArray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [4,3,5,4]
        // Output: 2
        int[] nums = new int[]{4, 3, 5, 4};
        int expected = 2;

        int actual = solution.medianOfUniquenessArray(nums);

        assertEquals(expected, actual);
    }
}
