package leetcode.arrays.lc_0334_increasing_triplet_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0334_IncreasingTripletSubsequence}.
 * Problem: Increasing Triplet Subsequence - https://leetcode.com/problems/increasing-triplet-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0334_IncreasingTripletSubsequenceTest {

    private final Solution0334_IncreasingTripletSubsequence solution = new Solution0334_IncreasingTripletSubsequence();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5]
        // Output: true
        int[] nums = new int[]{1, 2, 3, 4, 5};
        boolean expected = true;

        boolean actual = solution.increasingTriplet(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,4,3,2,1]
        // Output: false
        int[] nums = new int[]{5, 4, 3, 2, 1};
        boolean expected = false;

        boolean actual = solution.increasingTriplet(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,1,5,0,4,6]
        // Output: true
        int[] nums = new int[]{2, 1, 5, 0, 4, 6};
        boolean expected = true;

        boolean actual = solution.increasingTriplet(nums);

        assertEquals(expected, actual);
    }
}
