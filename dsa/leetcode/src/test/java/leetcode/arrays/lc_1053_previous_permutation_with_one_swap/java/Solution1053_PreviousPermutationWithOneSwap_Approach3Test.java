package leetcode.arrays.lc_1053_previous_permutation_with_one_swap.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1053_PreviousPermutationWithOneSwap_Approach3}.
 * Problem: Previous Permutation With One Swap - https://leetcode.com/problems/previous-permutation-with-one-swap/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1053_PreviousPermutationWithOneSwap_Approach3Test {

    private final Solution1053_PreviousPermutationWithOneSwap_Approach3 solution = new Solution1053_PreviousPermutationWithOneSwap_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [3,2,1]
        // Output: [3,1,2]
        int[] arr = new int[]{3, 2, 1};
        int[] expected = new int[]{3, 1, 2};

        int[] actual = solution.prevPermOpt1(arr);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,1,5]
        // Output: [1,1,5]
        int[] arr = new int[]{1, 1, 5};
        int[] expected = new int[]{1, 1, 5};

        int[] actual = solution.prevPermOpt1(arr);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [1,9,4,6,7]
        // Output: [1,7,4,6,9]
        int[] arr = new int[]{1, 9, 4, 6, 7};
        int[] expected = new int[]{1, 7, 4, 6, 9};

        int[] actual = solution.prevPermOpt1(arr);

        assertArrayEquals(expected, actual);
    }
}
