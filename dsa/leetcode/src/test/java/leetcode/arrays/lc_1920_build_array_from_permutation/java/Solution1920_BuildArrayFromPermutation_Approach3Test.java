package leetcode.arrays.lc_1920_build_array_from_permutation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1920_BuildArrayFromPermutation_Approach3}.
 * Problem: Build Array from Permutation - https://leetcode.com/problems/build-array-from-permutation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1920_BuildArrayFromPermutation_Approach3Test {

    private final Solution1920_BuildArrayFromPermutation_Approach3 solution = new Solution1920_BuildArrayFromPermutation_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,2,1,5,3,4]
        // Output: [0,1,2,4,5,3]
        int[] nums = new int[]{0, 2, 1, 5, 3, 4};
        int[] expected = new int[]{0, 1, 2, 4, 5, 3};

        int[] actual = solution.buildArray(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,0,1,2,3,4]
        // Output: [4,5,0,1,2,3]
        int[] nums = new int[]{5, 0, 1, 2, 3, 4};
        int[] expected = new int[]{4, 5, 0, 1, 2, 3};

        int[] actual = solution.buildArray(nums);

        assertArrayEquals(expected, actual);
    }
}
