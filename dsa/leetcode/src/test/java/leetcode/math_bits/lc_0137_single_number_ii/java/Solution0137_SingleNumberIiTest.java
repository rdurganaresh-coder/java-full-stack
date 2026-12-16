package leetcode.math_bits.lc_0137_single_number_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0137_SingleNumberIi}.
 * Problem: Single Number II - https://leetcode.com/problems/single-number-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0137_SingleNumberIiTest {

    private final Solution0137_SingleNumberIi solution = new Solution0137_SingleNumberIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,2,3,2]
        // Output: 3
        int[] nums = new int[]{2, 2, 3, 2};
        int expected = 3;

        int actual = solution.singleNumber(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,1,0,1,0,1,99]
        // Output: 99
        int[] nums = new int[]{0, 1, 0, 1, 0, 1, 99};
        int expected = 99;

        int actual = solution.singleNumber(nums);

        assertEquals(expected, actual);
    }
}
