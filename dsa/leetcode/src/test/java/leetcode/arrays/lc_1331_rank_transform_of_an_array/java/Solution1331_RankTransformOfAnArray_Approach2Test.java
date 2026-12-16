package leetcode.arrays.lc_1331_rank_transform_of_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1331_RankTransformOfAnArray_Approach2}.
 * Problem: Rank Transform of an Array - https://leetcode.com/problems/rank-transform-of-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1331_RankTransformOfAnArray_Approach2Test {

    private final Solution1331_RankTransformOfAnArray_Approach2 solution = new Solution1331_RankTransformOfAnArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [40,10,20,30]
        // Output: [4,1,2,3]
        int[] arr = new int[]{40, 10, 20, 30};
        int[] expected = new int[]{4, 1, 2, 3};

        int[] actual = solution.arrayRankTransform(arr);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [100,100,100]
        // Output: [1,1,1]
        int[] arr = new int[]{100, 100, 100};
        int[] expected = new int[]{1, 1, 1};

        int[] actual = solution.arrayRankTransform(arr);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [37,12,28,9,100,56,80,5,12]
        // Output: [5,3,4,2,8,6,7,1,3]
        int[] arr = new int[]{37, 12, 28, 9, 100, 56, 80, 5, 12};
        int[] expected = new int[]{5, 3, 4, 2, 8, 6, 7, 1, 3};

        int[] actual = solution.arrayRankTransform(arr);

        assertArrayEquals(expected, actual);
    }
}
