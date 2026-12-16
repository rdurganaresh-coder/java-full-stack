package leetcode.arrays.lc_2449_minimum_number_of_operations_to_make_arrays_similar.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar}.
 * Problem: Minimum Number of Operations to Make Arrays Similar - https://leetcode.com/problems/minimum-number-of-operations-to-make-arrays-similar/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2449_MinimumNumberOfOperationsToMakeArraysSimilarTest {

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [8,12,6], target = [2,14,10]
        // Output: 2
        int[] nums = new int[]{8, 12, 6};
        int[] target = new int[]{2, 14, 10};
        long expected = 2L;

        long actual = Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar.makeSimilar(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,5], target = [4,1,3]
        // Output: 1
        int[] nums = new int[]{1, 2, 5};
        int[] target = new int[]{4, 1, 3};
        long expected = 1L;

        long actual = Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar.makeSimilar(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,1,1,1], target = [1,1,1,1,1]
        // Output: 0
        int[] nums = new int[]{1, 1, 1, 1, 1};
        int[] target = new int[]{1, 1, 1, 1, 1};
        long expected = 0L;

        long actual = Solution2449_MinimumNumberOfOperationsToMakeArraysSimilar.makeSimilar(nums, target);

        assertEquals(expected, actual);
    }
}
