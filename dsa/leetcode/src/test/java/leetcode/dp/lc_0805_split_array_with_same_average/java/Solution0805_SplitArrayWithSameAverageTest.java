package leetcode.dp.lc_0805_split_array_with_same_average.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0805_SplitArrayWithSameAverage}.
 * Problem: Split Array With Same Average - https://leetcode.com/problems/split-array-with-same-average/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0805_SplitArrayWithSameAverageTest {

    private final Solution0805_SplitArrayWithSameAverage solution = new Solution0805_SplitArrayWithSameAverage();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5,6,7,8]
        // Output: true
        int[] nums = new int[]{1, 2, 3, 4, 5, 6, 7, 8};
        boolean expected = true;

        boolean actual = solution.splitArraySameAverage(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,1]
        // Output: false
        int[] nums = new int[]{3, 1};
        boolean expected = false;

        boolean actual = solution.splitArraySameAverage(nums);

        assertEquals(expected, actual);
    }
}
