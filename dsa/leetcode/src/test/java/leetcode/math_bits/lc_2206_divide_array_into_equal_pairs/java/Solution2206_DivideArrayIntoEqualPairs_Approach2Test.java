package leetcode.math_bits.lc_2206_divide_array_into_equal_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2206_DivideArrayIntoEqualPairs_Approach2}.
 * Problem: Divide Array Into Equal Pairs - https://leetcode.com/problems/divide-array-into-equal-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2206_DivideArrayIntoEqualPairs_Approach2Test {

    private final Solution2206_DivideArrayIntoEqualPairs_Approach2 solution = new Solution2206_DivideArrayIntoEqualPairs_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,2,3,2,2,2]
        // Output: true
        int[] nums = new int[]{3, 2, 3, 2, 2, 2};
        boolean expected = true;

        boolean actual = solution.divideArray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4]
        // Output: false
        int[] nums = new int[]{1, 2, 3, 4};
        boolean expected = false;

        boolean actual = solution.divideArray(nums);

        assertEquals(expected, actual);
    }
}
