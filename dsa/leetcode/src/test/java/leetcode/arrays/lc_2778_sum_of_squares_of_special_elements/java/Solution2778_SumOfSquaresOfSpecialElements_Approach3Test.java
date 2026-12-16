package leetcode.arrays.lc_2778_sum_of_squares_of_special_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2778_SumOfSquaresOfSpecialElements_Approach3}.
 * Problem: Sum of Squares of Special Elements - https://leetcode.com/problems/sum-of-squares-of-special-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2778_SumOfSquaresOfSpecialElements_Approach3Test {

    private final Solution2778_SumOfSquaresOfSpecialElements_Approach3 solution = new Solution2778_SumOfSquaresOfSpecialElements_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4]
        // Output: 21
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 21;

        int actual = solution.sumOfSquares(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,7,1,19,18,3]
        // Output: 63
        int[] nums = new int[]{2, 7, 1, 19, 18, 3};
        int expected = 63;

        int actual = solution.sumOfSquares(nums);

        assertEquals(expected, actual);
    }
}
