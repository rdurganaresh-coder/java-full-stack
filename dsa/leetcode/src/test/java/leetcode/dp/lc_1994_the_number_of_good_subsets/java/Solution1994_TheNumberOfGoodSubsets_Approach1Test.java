package leetcode.dp.lc_1994_the_number_of_good_subsets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1994_TheNumberOfGoodSubsets_Approach1}.
 * Problem: The Number of Good Subsets - https://leetcode.com/problems/the-number-of-good-subsets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1994_TheNumberOfGoodSubsets_Approach1Test {

    private final Solution1994_TheNumberOfGoodSubsets_Approach1 solution = new Solution1994_TheNumberOfGoodSubsets_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4]
        // Output: 6
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 6;

        int actual = solution.numberOfGoodSubsets(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,2,3,15]
        // Output: 5
        int[] nums = new int[]{4, 2, 3, 15};
        int expected = 5;

        int actual = solution.numberOfGoodSubsets(nums);

        assertEquals(expected, actual);
    }
}
