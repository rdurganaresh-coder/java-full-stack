package leetcode.math_bits.lc_2917_find_the_k_or_of_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2917_FindTheKOrOfAnArray}.
 * Problem: Find the K-or of an Array - https://leetcode.com/problems/find-the-k-or-of-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2917_FindTheKOrOfAnArrayTest {

    private final Solution2917_FindTheKOrOfAnArray solution = new Solution2917_FindTheKOrOfAnArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [7,12,9,8,9,15], k = 4
        // Output: 9
        int[] nums = new int[]{7, 12, 9, 8, 9, 15};
        int k = 4;
        int expected = 9;

        int actual = solution.findKOr(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,12,1,11,4,5], k = 6
        // Output: 0
        int[] nums = new int[]{2, 12, 1, 11, 4, 5};
        int k = 6;
        int expected = 0;

        int actual = solution.findKOr(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [10,8,5,9,11,6,8], k = 1
        // Output: 15
        int[] nums = new int[]{10, 8, 5, 9, 11, 6, 8};
        int k = 1;
        int expected = 15;

        int actual = solution.findKOr(nums, k);

        assertEquals(expected, actual);
    }
}
