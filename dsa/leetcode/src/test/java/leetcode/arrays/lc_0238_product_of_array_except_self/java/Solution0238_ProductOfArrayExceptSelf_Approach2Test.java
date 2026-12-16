package leetcode.arrays.lc_0238_product_of_array_except_self.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0238_ProductOfArrayExceptSelf_Approach2}.
 * Problem: Product of Array Except Self - https://leetcode.com/problems/product-of-array-except-self/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0238_ProductOfArrayExceptSelf_Approach2Test {

    private final Solution0238_ProductOfArrayExceptSelf_Approach2 solution = new Solution0238_ProductOfArrayExceptSelf_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4]
        // Output: [24,12,8,6]
        int[] nums = new int[]{1, 2, 3, 4};
        int[] expected = new int[]{24, 12, 8, 6};

        int[] actual = solution.productExceptSelf(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-1,1,0,-3,3]
        // Output: [0,0,9,0,0]
        int[] nums = new int[]{-1, 1, 0, -3, 3};
        int[] expected = new int[]{0, 0, 9, 0, 0};

        int[] actual = solution.productExceptSelf(nums);

        assertArrayEquals(expected, actual);
    }
}
