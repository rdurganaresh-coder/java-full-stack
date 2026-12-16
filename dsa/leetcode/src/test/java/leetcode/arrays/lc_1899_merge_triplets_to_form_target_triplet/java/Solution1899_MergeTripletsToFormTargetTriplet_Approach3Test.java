package leetcode.arrays.lc_1899_merge_triplets_to_form_target_triplet.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1899_MergeTripletsToFormTargetTriplet_Approach3}.
 * Problem: Merge Triplets to Form Target Triplet - https://leetcode.com/problems/merge-triplets-to-form-target-triplet/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1899_MergeTripletsToFormTargetTriplet_Approach3Test {

    private final Solution1899_MergeTripletsToFormTargetTriplet_Approach3 solution = new Solution1899_MergeTripletsToFormTargetTriplet_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  triplets = [[2,5,3],[1,8,4],[1,7,5]], target = [2,7,5]
        // Output: true
        int[][] triplets = new int[][]{{2, 5, 3}, {1, 8, 4}, {1, 7, 5}};
        int[] target = new int[]{2, 7, 5};
        boolean expected = true;

        boolean actual = solution.mergeTriplets(triplets, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  triplets = [[3,4,5],[4,5,6]], target = [3,2,5]
        // Output: false
        int[][] triplets = new int[][]{{3, 4, 5}, {4, 5, 6}};
        int[] target = new int[]{3, 2, 5};
        boolean expected = false;

        boolean actual = solution.mergeTriplets(triplets, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  triplets = [[2,5,3],[2,3,4],[1,2,5],[5,2,3]], target = [5,5,5]
        // Output: true
        int[][] triplets = new int[][]{{2, 5, 3}, {2, 3, 4}, {1, 2, 5}, {5, 2, 3}};
        int[] target = new int[]{5, 5, 5};
        boolean expected = true;

        boolean actual = solution.mergeTriplets(triplets, target);

        assertEquals(expected, actual);
    }
}
