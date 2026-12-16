package leetcode.trees.lc_2003_smallest_missing_genetic_value_in_each_subtree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1}.
 * Problem: Smallest Missing Genetic Value in Each Subtree - https://leetcode.com/problems/smallest-missing-genetic-value-in-each-subtree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1Test {

    private final Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1 solution = new Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  parents = [-1,0,0,2], nums = [1,2,3,4]
        // Output: [5,1,1,1]
        int[] parents = new int[]{-1, 0, 0, 2};
        int[] nums = new int[]{1, 2, 3, 4};
        int[] expected = new int[]{5, 1, 1, 1};

        int[] actual = solution.smallestMissingValueSubtree(parents, nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  parents = [-1,0,1,0,3,3], nums = [5,4,6,2,1,3]
        // Output: [7,1,1,4,2,1]
        int[] parents = new int[]{-1, 0, 1, 0, 3, 3};
        int[] nums = new int[]{5, 4, 6, 2, 1, 3};
        int[] expected = new int[]{7, 1, 1, 4, 2, 1};

        int[] actual = solution.smallestMissingValueSubtree(parents, nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  parents = [-1,2,3,0,2,4,1], nums = [2,3,4,5,6,7,8]
        // Output: [1,1,1,1,1,1,1]
        int[] parents = new int[]{-1, 2, 3, 0, 2, 4, 1};
        int[] nums = new int[]{2, 3, 4, 5, 6, 7, 8};
        int[] expected = new int[]{1, 1, 1, 1, 1, 1, 1};

        int[] actual = solution.smallestMissingValueSubtree(parents, nums);

        assertArrayEquals(expected, actual);
    }
}
