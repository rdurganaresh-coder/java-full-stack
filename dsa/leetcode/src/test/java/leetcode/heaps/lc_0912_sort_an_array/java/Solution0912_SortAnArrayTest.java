package leetcode.heaps.lc_0912_sort_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0912_SortAnArray}.
 * Problem: Sort an Array - https://leetcode.com/problems/sort-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0912_SortAnArrayTest {

    private final Solution0912_SortAnArray solution = new Solution0912_SortAnArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,2,3,1]
        // Output: [1,2,3,5]
        int[] nums = new int[]{5, 2, 3, 1};
        int[] expected = new int[]{1, 2, 3, 5};

        int[] actual = solution.sortArray(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,1,1,2,0,0]
        // Output: [0,0,1,1,2,5]
        int[] nums = new int[]{5, 1, 1, 2, 0, 0};
        int[] expected = new int[]{0, 0, 1, 1, 2, 5};

        int[] actual = solution.sortArray(nums);

        assertArrayEquals(expected, actual);
    }
}
