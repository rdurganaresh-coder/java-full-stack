package leetcode.arrays.lc_1144_decrease_elements_to_make_array_zigzag.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1144_DecreaseElementsToMakeArrayZigzag}.
 * Problem: Decrease Elements To Make Array Zigzag - https://leetcode.com/problems/decrease-elements-to-make-array-zigzag/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1144_DecreaseElementsToMakeArrayZigzagTest {

    private final Solution1144_DecreaseElementsToMakeArrayZigzag solution = new Solution1144_DecreaseElementsToMakeArrayZigzag();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3]
        // Output: 2
        int[] nums = new int[]{1, 2, 3};
        int expected = 2;

        int actual = solution.movesToMakeZigzag(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [9,6,1,6,2]
        // Output: 4
        int[] nums = new int[]{9, 6, 1, 6, 2};
        int expected = 4;

        int actual = solution.movesToMakeZigzag(nums);

        assertEquals(expected, actual);
    }
}
