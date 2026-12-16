package leetcode.binary_search.lc_1608_special_array_with_x_elements_greater_than_or_equal_x.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2}.
 * Problem: Special Array With X Elements Greater Than or Equal X - https://leetcode.com/problems/special-array-with-x-elements-greater-than-or-equal-x/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2Test {

    private final Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2 solution = new Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,5]
        // Output: 2
        int[] nums = new int[]{3, 5};
        int expected = 2;

        int actual = solution.specialArray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,0]
        // Output: -1
        int[] nums = new int[]{0, 0};
        int expected = -1;

        int actual = solution.specialArray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [0,4,3,0,4]
        // Output: 3
        int[] nums = new int[]{0, 4, 3, 0, 4};
        int expected = 3;

        int actual = solution.specialArray(nums);

        assertEquals(expected, actual);
    }
}
