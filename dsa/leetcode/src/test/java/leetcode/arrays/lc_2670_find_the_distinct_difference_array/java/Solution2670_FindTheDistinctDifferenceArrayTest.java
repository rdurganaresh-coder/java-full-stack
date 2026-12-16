package leetcode.arrays.lc_2670_find_the_distinct_difference_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2670_FindTheDistinctDifferenceArray}.
 * Problem: Find the Distinct Difference Array - https://leetcode.com/problems/find-the-distinct-difference-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2670_FindTheDistinctDifferenceArrayTest {

    private final Solution2670_FindTheDistinctDifferenceArray solution = new Solution2670_FindTheDistinctDifferenceArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5]
        // Output: [-3,-1,1,3,5]
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int[] expected = new int[]{-3, -1, 1, 3, 5};

        int[] actual = solution.distinctDifferenceArray(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,2,3,4,2]
        // Output: [-2,-1,0,2,3]
        int[] nums = new int[]{3, 2, 3, 4, 2};
        int[] expected = new int[]{-2, -1, 0, 2, 3};

        int[] actual = solution.distinctDifferenceArray(nums);

        assertArrayEquals(expected, actual);
    }
}
