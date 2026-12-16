package leetcode.math_bits.lc_1822_sign_of_the_product_of_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1822_SignOfTheProductOfAnArray_Approach2}.
 * Problem: Sign of the Product of an Array - https://leetcode.com/problems/sign-of-the-product-of-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1822_SignOfTheProductOfAnArray_Approach2Test {

    private final Solution1822_SignOfTheProductOfAnArray_Approach2 solution = new Solution1822_SignOfTheProductOfAnArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [-1,-2,-3,-4,3,2,1]
        // Output: 1
        int[] nums = new int[]{-1, -2, -3, -4, 3, 2, 1};
        int expected = 1;

        int actual = solution.arraySign(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,5,0,2,-3]
        // Output: 0
        int[] nums = new int[]{1, 5, 0, 2, -3};
        int expected = 0;

        int actual = solution.arraySign(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [-1,1,-1,1,-1]
        // Output: -1
        int[] nums = new int[]{-1, 1, -1, 1, -1};
        int expected = -1;

        int actual = solution.arraySign(nums);

        assertEquals(expected, actual);
    }
}
