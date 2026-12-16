package leetcode.heaps.lc_0632_smallest_range_covering_elements_from_k_lists.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0632_SmallestRangeCoveringElementsFromKLists_Approach1}.
 * Problem: Smallest Range Covering Elements from K Lists - https://leetcode.com/problems/smallest-range-covering-elements-from-k-lists/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0632_SmallestRangeCoveringElementsFromKLists_Approach1Test {

    private final Solution0632_SmallestRangeCoveringElementsFromKLists_Approach1 solution = new Solution0632_SmallestRangeCoveringElementsFromKLists_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [[4,10,15,24,26],[0,9,12,20],[5,18,22,30]]
        // Output: [20,24]
        List<List<Integer>> nums = new ArrayList<>(List.of(List.of(4, 10, 15, 24, 26), List.of(0, 9, 12, 20), List.of(5, 18, 22, 30)));
        int[] expected = new int[]{20, 24};

        int[] actual = solution.smallestRange(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [[1,2,3],[1,2,3],[1,2,3]]
        // Output: [1,1]
        List<List<Integer>> nums = new ArrayList<>(List.of(List.of(1, 2, 3), List.of(1, 2, 3), List.of(1, 2, 3)));
        int[] expected = new int[]{1, 1};

        int[] actual = solution.smallestRange(nums);

        assertArrayEquals(expected, actual);
    }
}
