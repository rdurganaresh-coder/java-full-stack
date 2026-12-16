package leetcode.arrays.lc_2164_sort_even_and_odd_indices_independently.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2164_SortEvenAndOddIndicesIndependently}.
 * Problem: Sort Even and Odd Indices Independently - https://leetcode.com/problems/sort-even-and-odd-indices-independently/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2164_SortEvenAndOddIndicesIndependentlyTest {

    private final Solution2164_SortEvenAndOddIndicesIndependently solution = new Solution2164_SortEvenAndOddIndicesIndependently();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,1,2,3]
        // Output: [2,3,4,1]
        int[] nums = new int[]{4, 1, 2, 3};
        int[] expected = new int[]{2, 3, 4, 1};

        int[] actual = solution.sortEvenOdd(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,1]
        // Output: [2,1]
        int[] nums = new int[]{2, 1};
        int[] expected = new int[]{2, 1};

        int[] actual = solution.sortEvenOdd(nums);

        assertArrayEquals(expected, actual);
    }
}
