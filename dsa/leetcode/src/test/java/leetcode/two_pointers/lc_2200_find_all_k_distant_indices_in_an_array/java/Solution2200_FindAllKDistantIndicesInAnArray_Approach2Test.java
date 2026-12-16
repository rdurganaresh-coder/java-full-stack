package leetcode.two_pointers.lc_2200_find_all_k_distant_indices_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2200_FindAllKDistantIndicesInAnArray_Approach2}.
 * Problem: Find All K-Distant Indices in an Array - https://leetcode.com/problems/find-all-k-distant-indices-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2200_FindAllKDistantIndicesInAnArray_Approach2Test {

    private final Solution2200_FindAllKDistantIndicesInAnArray_Approach2 solution = new Solution2200_FindAllKDistantIndicesInAnArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,4,9,1,3,9,5], key = 9, k = 1
        // Output: [1,2,3,4,5,6]
        int[] nums = new int[]{3, 4, 9, 1, 3, 9, 5};
        int key = 9;
        int k = 1;
        List<Integer> expected = List.of(1, 2, 3, 4, 5, 6);

        List<Integer> actual = solution.findKDistantIndices(nums, key, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2,2,2,2], key = 2, k = 2
        // Output: [0,1,2,3,4]
        int[] nums = new int[]{2, 2, 2, 2, 2};
        int key = 2;
        int k = 2;
        List<Integer> expected = List.of(0, 1, 2, 3, 4);

        List<Integer> actual = solution.findKDistantIndices(nums, key, k);

        assertEquals(expected, actual);
    }
}
