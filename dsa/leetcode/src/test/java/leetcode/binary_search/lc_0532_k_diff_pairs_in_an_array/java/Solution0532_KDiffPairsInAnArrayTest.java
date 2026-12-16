package leetcode.binary_search.lc_0532_k_diff_pairs_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0532_KDiffPairsInAnArray}.
 * Problem: K-diff Pairs in an Array - https://leetcode.com/problems/k-diff-pairs-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0532_KDiffPairsInAnArrayTest {

    private final Solution0532_KDiffPairsInAnArray solution = new Solution0532_KDiffPairsInAnArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,1,4,1,5], k = 2
        // Output: 2
        int[] nums = new int[]{3, 1, 4, 1, 5};
        int k = 2;
        int expected = 2;

        int actual = solution.findPairs(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,5], k = 1
        // Output: 4
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int k = 1;
        int expected = 4;

        int actual = solution.findPairs(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,3,1,5,4], k = 0
        // Output: 1
        int[] nums = new int[]{1, 3, 1, 5, 4};
        int k = 0;
        int expected = 1;

        int actual = solution.findPairs(nums, k);

        assertEquals(expected, actual);
    }
}
