package leetcode.arrays.lc_2640_find_the_score_of_all_prefixes_of_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2640_FindTheScoreOfAllPrefixesOfAnArray}.
 * Problem: Find the Score of All Prefixes of an Array - https://leetcode.com/problems/find-the-score-of-all-prefixes-of-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2640_FindTheScoreOfAllPrefixesOfAnArrayTest {

    private final Solution2640_FindTheScoreOfAllPrefixesOfAnArray solution = new Solution2640_FindTheScoreOfAllPrefixesOfAnArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,7,5,10]
        // Output: [4,10,24,36,56]
        int[] nums = new int[]{2, 3, 7, 5, 10};
        long[] expected = new long[]{4L, 10L, 24L, 36L, 56L};

        long[] actual = solution.findPrefixScore(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,2,4,8,16]
        // Output: [2,4,8,16,32,64]
        int[] nums = new int[]{1, 1, 2, 4, 8, 16};
        long[] expected = new long[]{2L, 4L, 8L, 16L, 32L, 64L};

        long[] actual = solution.findPrefixScore(nums);

        assertArrayEquals(expected, actual);
    }
}
