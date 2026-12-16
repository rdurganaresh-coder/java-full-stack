package leetcode.arrays.lc_2154_keep_multiplying_found_values_by_two.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1}.
 * Problem: Keep Multiplying Found Values by Two - https://leetcode.com/problems/keep-multiplying-found-values-by-two/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1Test {

    private final Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1 solution = new Solution2154_KeepMultiplyingFoundValuesByTwo_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,3,6,1,12], original = 3
        // Output: 24
        int[] nums = new int[]{5, 3, 6, 1, 12};
        int original = 3;
        int expected = 24;

        int actual = solution.findFinalValue(nums, original);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,7,9], original = 4
        // Output: 4
        int[] nums = new int[]{2, 7, 9};
        int original = 4;
        int expected = 4;

        int actual = solution.findFinalValue(nums, original);

        assertEquals(expected, actual);
    }
}
