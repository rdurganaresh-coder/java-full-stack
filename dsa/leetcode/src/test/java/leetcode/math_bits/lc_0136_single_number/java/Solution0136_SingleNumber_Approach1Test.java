package leetcode.math_bits.lc_0136_single_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0136_SingleNumber_Approach1}.
 * Problem: Single Number - https://leetcode.com/problems/single-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0136_SingleNumber_Approach1Test {

    private final Solution0136_SingleNumber_Approach1 solution = new Solution0136_SingleNumber_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,2,1]
        // Output: 1
        int[] nums = new int[]{2, 2, 1};
        int expected = 1;

        int actual = solution.singleNumber(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,1,2,1,2]
        // Output: 4
        int[] nums = new int[]{4, 1, 2, 1, 2};
        int expected = 4;

        int actual = solution.singleNumber(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1]
        // Output: 1
        int[] nums = new int[]{1};
        int expected = 1;

        int actual = solution.singleNumber(nums);

        assertEquals(expected, actual);
    }
}
