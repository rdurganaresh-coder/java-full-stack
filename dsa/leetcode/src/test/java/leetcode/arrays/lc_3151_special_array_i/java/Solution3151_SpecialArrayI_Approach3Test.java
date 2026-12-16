package leetcode.arrays.lc_3151_special_array_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3151_SpecialArrayI_Approach3}.
 * Problem: Special Array I - https://leetcode.com/problems/special-array-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3151_SpecialArrayI_Approach3Test {

    private final Solution3151_SpecialArrayI_Approach3 solution = new Solution3151_SpecialArrayI_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1]
        // Output: true
        int[] nums = new int[]{1};
        boolean expected = true;

        boolean actual = solution.isArraySpecial(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,1,4]
        // Output: true
        int[] nums = new int[]{2, 1, 4};
        boolean expected = true;

        boolean actual = solution.isArraySpecial(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [4,3,1,6]
        // Output: false
        int[] nums = new int[]{4, 3, 1, 6};
        boolean expected = false;

        boolean actual = solution.isArraySpecial(nums);

        assertEquals(expected, actual);
    }
}
