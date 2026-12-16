package leetcode.math_bits.lc_1250_check_if_it_is_a_good_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1250_CheckIfItIsAGoodArray_Approach1}.
 * Problem: Check If It Is a Good Array - https://leetcode.com/problems/check-if-it-is-a-good-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1250_CheckIfItIsAGoodArray_Approach1Test {

    private final Solution1250_CheckIfItIsAGoodArray_Approach1 solution = new Solution1250_CheckIfItIsAGoodArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [12,5,7,23]
        // Output: true
        int[] nums = new int[]{12, 5, 7, 23};
        boolean expected = true;

        boolean actual = solution.isGoodArray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [29,6,10]
        // Output: true
        int[] nums = new int[]{29, 6, 10};
        boolean expected = true;

        boolean actual = solution.isGoodArray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,6]
        // Output: false
        int[] nums = new int[]{3, 6};
        boolean expected = false;

        boolean actual = solution.isGoodArray(nums);

        assertEquals(expected, actual);
    }
}
