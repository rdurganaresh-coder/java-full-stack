package leetcode.binary_search.lc_2251_number_of_flowers_in_full_bloom.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2251_NumberOfFlowersInFullBloom_Approach1}.
 * Problem: Number of Flowers in Full Bloom - https://leetcode.com/problems/number-of-flowers-in-full-bloom/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2251_NumberOfFlowersInFullBloom_Approach1Test {

    private final Solution2251_NumberOfFlowersInFullBloom_Approach1 solution = new Solution2251_NumberOfFlowersInFullBloom_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  flowers = [[1,6],[3,7],[9,12],[4,13]], people = [2,3,7,11]
        // Output: [1,2,2,2]
        int[][] flowers = new int[][]{{1, 6}, {3, 7}, {9, 12}, {4, 13}};
        int[] people = new int[]{2, 3, 7, 11};
        int[] expected = new int[]{1, 2, 2, 2};

        int[] actual = solution.fullBloomFlowers(flowers, people);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  flowers = [[1,10],[3,3]], people = [3,3,2]
        // Output: [2,2,1]
        int[][] flowers = new int[][]{{1, 10}, {3, 3}};
        int[] people = new int[]{3, 3, 2};
        int[] expected = new int[]{2, 2, 1};

        int[] actual = solution.fullBloomFlowers(flowers, people);

        assertArrayEquals(expected, actual);
    }
}
