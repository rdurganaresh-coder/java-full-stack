package leetcode.arrays.lc_2475_number_of_unequal_triplets_in_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2475_NumberOfUnequalTripletsInArray}.
 * Problem: Number of Unequal Triplets in Array - https://leetcode.com/problems/number-of-unequal-triplets-in-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2475_NumberOfUnequalTripletsInArrayTest {

    private final Solution2475_NumberOfUnequalTripletsInArray solution = new Solution2475_NumberOfUnequalTripletsInArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,4,2,4,3]
        // Output: 3
        int[] nums = new int[]{4, 4, 2, 4, 3};
        int expected = 3;

        int actual = solution.unequalTriplets(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1,1,1]
        // Output: 0
        int[] nums = new int[]{1, 1, 1, 1, 1};
        int expected = 0;

        int actual = solution.unequalTriplets(nums);

        assertEquals(expected, actual);
    }
}
