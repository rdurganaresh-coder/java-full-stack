package leetcode.arrays.lc_1470_shuffle_the_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1470_ShuffleTheArray_Approach1}.
 * Problem: Shuffle the Array - https://leetcode.com/problems/shuffle-the-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1470_ShuffleTheArray_Approach1Test {

    private final Solution1470_ShuffleTheArray_Approach1 solution = new Solution1470_ShuffleTheArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,5,1,3,4,7], n = 3
        // Output: [2,3,5,4,1,7]
        int[] nums = new int[]{2, 5, 1, 3, 4, 7};
        int n = 3;
        int[] expected = new int[]{2, 3, 5, 4, 1, 7};

        int[] actual = solution.shuffle(nums, n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,4,3,2,1], n = 4
        // Output: [1,4,2,3,3,2,4,1]
        int[] nums = new int[]{1, 2, 3, 4, 4, 3, 2, 1};
        int n = 4;
        int[] expected = new int[]{1, 4, 2, 3, 3, 2, 4, 1};

        int[] actual = solution.shuffle(nums, n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,2,2], n = 2
        // Output: [1,2,1,2]
        int[] nums = new int[]{1, 1, 2, 2};
        int n = 2;
        int[] expected = new int[]{1, 2, 1, 2};

        int[] actual = solution.shuffle(nums, n);

        assertArrayEquals(expected, actual);
    }
}
