package leetcode.trees.lc_3331_find_subtree_sizes_after_changes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3331_FindSubtreeSizesAfterChanges_Approach1}.
 * Problem: Find Subtree Sizes After Changes - https://leetcode.com/problems/find-subtree-sizes-after-changes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3331_FindSubtreeSizesAfterChanges_Approach1Test {

    private final Solution3331_FindSubtreeSizesAfterChanges_Approach1 solution = new Solution3331_FindSubtreeSizesAfterChanges_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  parent = [-1,0,0,1,1,1], s = "abaabc"
        // Output: [6,3,1,1,1,1]
        int[] parent = new int[]{-1, 0, 0, 1, 1, 1};
        String s = "abaabc";
        int[] expected = new int[]{6, 3, 1, 1, 1, 1};

        int[] actual = solution.findSubtreeSizes(parent, s);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  parent = [-1,0,4,0,1], s = "abbba"
        // Output: [5,2,1,1,1]
        int[] parent = new int[]{-1, 0, 4, 0, 1};
        String s = "abbba";
        int[] expected = new int[]{5, 2, 1, 1, 1};

        int[] actual = solution.findSubtreeSizes(parent, s);

        assertArrayEquals(expected, actual);
    }
}
