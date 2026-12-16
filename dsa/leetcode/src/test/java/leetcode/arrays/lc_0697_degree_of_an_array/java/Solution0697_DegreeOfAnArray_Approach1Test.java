package leetcode.arrays.lc_0697_degree_of_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0697_DegreeOfAnArray_Approach1}.
 * Problem: Degree of an Array - https://leetcode.com/problems/degree-of-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0697_DegreeOfAnArray_Approach1Test {

    private final Solution0697_DegreeOfAnArray_Approach1 solution = new Solution0697_DegreeOfAnArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,2,3,1]
        // Output: 2
        int[] nums = new int[]{1, 2, 2, 3, 1};
        int expected = 2;

        int actual = solution.findShortestSubArray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,2,3,1,4,2]
        // Output: 6
        int[] nums = new int[]{1, 2, 2, 3, 1, 4, 2};
        int expected = 6;

        int actual = solution.findShortestSubArray(nums);

        assertEquals(expected, actual);
    }
}
