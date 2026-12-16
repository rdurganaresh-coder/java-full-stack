package leetcode.arrays.lc_3587_minimum_adjacent_swaps_to_alternate_parity.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1}.
 * Problem: Minimum Adjacent Swaps to Alternate Parity - https://leetcode.com/problems/minimum-adjacent-swaps-to-alternate-parity/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1Test {

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,4,6,5,7]
        // Output: 3
        int[] nums = new int[]{2, 4, 6, 5, 7};
        int expected = 3;

        int actual = Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1.minSwaps(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,4,5,7]
        // Output: 1
        int[] nums = new int[]{2, 4, 5, 7};
        int expected = 1;

        int actual = Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1.minSwaps(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3]
        // Output: 0
        int[] nums = new int[]{1, 2, 3};
        int expected = 0;

        int actual = Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1.minSwaps(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  nums = [4,5,6,8]
        // Output: -1
        int[] nums = new int[]{4, 5, 6, 8};
        int expected = -1;

        int actual = Solution3587_MinimumAdjacentSwapsToAlternateParity_Approach1.minSwaps(nums);

        assertEquals(expected, actual);
    }
}
