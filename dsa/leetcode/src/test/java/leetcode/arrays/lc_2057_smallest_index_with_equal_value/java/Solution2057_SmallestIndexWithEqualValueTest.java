package leetcode.arrays.lc_2057_smallest_index_with_equal_value.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2057_SmallestIndexWithEqualValue}.
 * Problem: Smallest Index With Equal Value - https://leetcode.com/problems/smallest-index-with-equal-value/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2057_SmallestIndexWithEqualValueTest {

    private final Solution2057_SmallestIndexWithEqualValue solution = new Solution2057_SmallestIndexWithEqualValue();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,2]
        // Output: 0
        int[] nums = new int[]{0, 1, 2};
        int expected = 0;

        int actual = solution.smallestEqual(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,3,2,1]
        // Output: 2
        int[] nums = new int[]{4, 3, 2, 1};
        int expected = 2;

        int actual = solution.smallestEqual(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,4,5,6,7,8,9,0]
        // Output: -1
        int[] nums = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 0};
        int expected = -1;

        int actual = solution.smallestEqual(nums);

        assertEquals(expected, actual);
    }
}
