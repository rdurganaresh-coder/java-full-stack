package leetcode.two_pointers.lc_0977_squares_of_a_sorted_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0977_SquaresOfASortedArray_Approach2}.
 * Problem: Squares of a Sorted Array - https://leetcode.com/problems/squares-of-a-sorted-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0977_SquaresOfASortedArray_Approach2Test {

    private final Solution0977_SquaresOfASortedArray_Approach2 solution = new Solution0977_SquaresOfASortedArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [-4,-1,0,3,10]
        // Output: [0,1,9,16,100]
        int[] nums = new int[]{-4, -1, 0, 3, 10};
        int[] expected = new int[]{0, 1, 9, 16, 100};

        int[] actual = solution.sortedSquares(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-7,-3,2,3,11]
        // Output: [4,9,9,49,121]
        int[] nums = new int[]{-7, -3, 2, 3, 11};
        int[] expected = new int[]{4, 9, 9, 49, 121};

        int[] actual = solution.sortedSquares(nums);

        assertArrayEquals(expected, actual);
    }
}
