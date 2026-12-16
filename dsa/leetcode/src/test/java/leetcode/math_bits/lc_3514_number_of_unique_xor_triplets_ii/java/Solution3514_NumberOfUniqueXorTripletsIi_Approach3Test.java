package leetcode.math_bits.lc_3514_number_of_unique_xor_triplets_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3514_NumberOfUniqueXorTripletsIi_Approach3}.
 * Problem: Number of Unique XOR Triplets II - https://leetcode.com/problems/number-of-unique-xor-triplets-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3514_NumberOfUniqueXorTripletsIi_Approach3Test {

    private final Solution3514_NumberOfUniqueXorTripletsIi_Approach3 solution = new Solution3514_NumberOfUniqueXorTripletsIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3]
        // Output: 2
        int[] nums = new int[]{1, 3};
        int expected = 2;

        int actual = solution.uniqueXorTriplets(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [6,7,8,9]
        // Output: 4
        int[] nums = new int[]{6, 7, 8, 9};
        int expected = 4;

        int actual = solution.uniqueXorTriplets(nums);

        assertEquals(expected, actual);
    }
}
