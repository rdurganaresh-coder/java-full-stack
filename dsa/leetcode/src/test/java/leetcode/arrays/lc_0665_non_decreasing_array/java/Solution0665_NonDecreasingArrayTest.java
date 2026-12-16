package leetcode.arrays.lc_0665_non_decreasing_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0665_NonDecreasingArray}.
 * Problem: Non-decreasing Array - https://leetcode.com/problems/non-decreasing-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0665_NonDecreasingArrayTest {

    private final Solution0665_NonDecreasingArray solution = new Solution0665_NonDecreasingArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,2,3]
        // Output: true
        int[] nums = new int[]{4, 2, 3};
        boolean expected = true;

        boolean actual = solution.checkPossibility(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,2,1]
        // Output: false
        int[] nums = new int[]{4, 2, 1};
        boolean expected = false;

        boolean actual = solution.checkPossibility(nums);

        assertEquals(expected, actual);
    }
}
