package leetcode.arrays.lc_1636_sort_array_by_increasing_frequency.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1636_SortArrayByIncreasingFrequency}.
 * Problem: Sort Array by Increasing Frequency - https://leetcode.com/problems/sort-array-by-increasing-frequency/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1636_SortArrayByIncreasingFrequencyTest {

    private final Solution1636_SortArrayByIncreasingFrequency solution = new Solution1636_SortArrayByIncreasingFrequency();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,2,2,2,3]
        // Output: [3,1,1,2,2,2]
        int[] nums = new int[]{1, 1, 2, 2, 2, 3};
        int[] expected = new int[]{3, 1, 1, 2, 2, 2};

        int[] actual = solution.frequencySort(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,1,3,2]
        // Output: [1,3,3,2,2]
        int[] nums = new int[]{2, 3, 1, 3, 2};
        int[] expected = new int[]{1, 3, 3, 2, 2};

        int[] actual = solution.frequencySort(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [-1,1,-6,4,5,-6,1,4,1]
        // Output: [5,-1,4,4,-6,-6,1,1,1]
        int[] nums = new int[]{-1, 1, -6, 4, 5, -6, 1, 4, 1};
        int[] expected = new int[]{5, -1, 4, 4, -6, -6, 1, 1, 1};

        int[] actual = solution.frequencySort(nums);

        assertArrayEquals(expected, actual);
    }
}
