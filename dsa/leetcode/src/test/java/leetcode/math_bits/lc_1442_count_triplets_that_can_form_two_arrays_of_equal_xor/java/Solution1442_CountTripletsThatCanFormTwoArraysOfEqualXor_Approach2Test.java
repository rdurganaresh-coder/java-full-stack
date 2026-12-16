package leetcode.math_bits.lc_1442_count_triplets_that_can_form_two_arrays_of_equal_xor.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2}.
 * Problem: Count Triplets That Can Form Two Arrays of Equal XOR - https://leetcode.com/problems/count-triplets-that-can-form-two-arrays-of-equal-xor/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2Test {

    private final Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2 solution = new Solution1442_CountTripletsThatCanFormTwoArraysOfEqualXor_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [2,3,1,6,7]
        // Output: 4
        int[] arr = new int[]{2, 3, 1, 6, 7};
        int expected = 4;

        int actual = solution.countTriplets(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,1,1,1,1]
        // Output: 10
        int[] arr = new int[]{1, 1, 1, 1, 1};
        int expected = 10;

        int actual = solution.countTriplets(arr);

        assertEquals(expected, actual);
    }
}
