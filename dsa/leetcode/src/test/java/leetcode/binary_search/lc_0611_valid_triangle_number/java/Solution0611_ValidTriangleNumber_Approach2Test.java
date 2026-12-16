package leetcode.binary_search.lc_0611_valid_triangle_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0611_ValidTriangleNumber_Approach2}.
 * Problem: Valid Triangle Number - https://leetcode.com/problems/valid-triangle-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0611_ValidTriangleNumber_Approach2Test {

    private final Solution0611_ValidTriangleNumber_Approach2 solution = new Solution0611_ValidTriangleNumber_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,2,3,4]
        // Output: 3
        int[] nums = new int[]{2, 2, 3, 4};
        int expected = 3;

        int actual = solution.triangleNumber(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,2,3,4]
        // Output: 4
        int[] nums = new int[]{4, 2, 3, 4};
        int expected = 4;

        int actual = solution.triangleNumber(nums);

        assertEquals(expected, actual);
    }
}
