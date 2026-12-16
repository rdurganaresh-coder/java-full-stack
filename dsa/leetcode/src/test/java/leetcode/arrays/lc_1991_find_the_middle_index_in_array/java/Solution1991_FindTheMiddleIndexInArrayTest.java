package leetcode.arrays.lc_1991_find_the_middle_index_in_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1991_FindTheMiddleIndexInArray}.
 * Problem: Find the Middle Index in Array - https://leetcode.com/problems/find-the-middle-index-in-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1991_FindTheMiddleIndexInArrayTest {

    private final Solution1991_FindTheMiddleIndexInArray solution = new Solution1991_FindTheMiddleIndexInArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,-1,8,4]
        // Output: 3
        int[] nums = new int[]{2, 3, -1, 8, 4};
        int expected = 3;

        int actual = solution.findMiddleIndex(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,-1,4]
        // Output: 2
        int[] nums = new int[]{1, -1, 4};
        int expected = 2;

        int actual = solution.findMiddleIndex(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,5]
        // Output: -1
        int[] nums = new int[]{2, 5};
        int expected = -1;

        int actual = solution.findMiddleIndex(nums);

        assertEquals(expected, actual);
    }
}
