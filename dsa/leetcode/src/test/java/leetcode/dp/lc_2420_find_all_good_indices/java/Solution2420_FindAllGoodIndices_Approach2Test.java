package leetcode.dp.lc_2420_find_all_good_indices.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2420_FindAllGoodIndices_Approach2}.
 * Problem: Find All Good Indices - https://leetcode.com/problems/find-all-good-indices/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2420_FindAllGoodIndices_Approach2Test {

    private final Solution2420_FindAllGoodIndices_Approach2 solution = new Solution2420_FindAllGoodIndices_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,1,1,3,4,1], k = 2
        // Output: [2,3]
        int[] nums = new int[]{2, 1, 1, 1, 3, 4, 1};
        int k = 2;
        List<Integer> expected = List.of(2, 3);

        List<Integer> actual = solution.goodIndices(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,1,1,2], k = 2
        // Output: []
        int[] nums = new int[]{2, 1, 1, 2};
        int k = 2;
        List<Integer> expected = List.of();

        List<Integer> actual = solution.goodIndices(nums, k);

        assertEquals(expected, actual);
    }
}
