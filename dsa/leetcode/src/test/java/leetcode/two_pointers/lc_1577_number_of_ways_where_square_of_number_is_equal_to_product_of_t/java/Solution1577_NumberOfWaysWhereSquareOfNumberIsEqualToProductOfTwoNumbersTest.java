package leetcode.two_pointers.lc_1577_number_of_ways_where_square_of_number_is_equal_to_product_of_t.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers}.
 * Problem: Number of Ways Where Square of Number Is Equal to Product of Two Numbers - https://leetcode.com/problems/number-of-ways-where-square-of-number-is-equal-to-product-of-two-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbersTest {

    private final Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers solution = new Solution1577_NumberOfWaysWhereSquareOfNumberIsEqualToProductOfTwoNumbers();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [7,4], nums2 = [5,2,8,9]
        // Output: 1
        int[] nums1 = new int[]{7, 4};
        int[] nums2 = new int[]{5, 2, 8, 9};
        int expected = 1;

        int actual = solution.numTriplets(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [1,1], nums2 = [1,1,1]
        // Output: 9
        int[] nums1 = new int[]{1, 1};
        int[] nums2 = new int[]{1, 1, 1};
        int expected = 9;

        int actual = solution.numTriplets(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [7,7,8,3], nums2 = [1,2,9,7]
        // Output: 2
        int[] nums1 = new int[]{7, 7, 8, 3};
        int[] nums2 = new int[]{1, 2, 9, 7};
        int expected = 2;

        int actual = solution.numTriplets(nums1, nums2);

        assertEquals(expected, actual);
    }
}
