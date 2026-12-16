package leetcode.arrays.lc_2948_make_lexicographically_smallest_array_by_swapping_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach3}.
 * Problem: Make Lexicographically Smallest Array by Swapping Elements - https://leetcode.com/problems/make-lexicographically-smallest-array-by-swapping-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach3Test {

    private final Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach3 solution = new Solution2948_MakeLexicographicallySmallestArrayBySwappingElements_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,5,3,9,8], limit = 2
        // Output: [1,3,5,8,9]
        int[] nums = new int[]{1, 5, 3, 9, 8};
        int limit = 2;
        int[] expected = new int[]{1, 3, 5, 8, 9};

        int[] actual = solution.lexicographicallySmallestArray(nums, limit);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,7,6,18,2,1], limit = 3
        // Output: [1,6,7,18,1,2]
        int[] nums = new int[]{1, 7, 6, 18, 2, 1};
        int limit = 3;
        int[] expected = new int[]{1, 6, 7, 18, 1, 2};

        int[] actual = solution.lexicographicallySmallestArray(nums, limit);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,7,28,19,10], limit = 3
        // Output: [1,7,28,19,10]
        int[] nums = new int[]{1, 7, 28, 19, 10};
        int limit = 3;
        int[] expected = new int[]{1, 7, 28, 19, 10};

        int[] actual = solution.lexicographicallySmallestArray(nums, limit);

        assertArrayEquals(expected, actual);
    }
}
