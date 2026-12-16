package leetcode.arrays.lc_2201_count_artifacts_that_can_be_extracted.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2201_CountArtifactsThatCanBeExtracted}.
 * Problem: Count Artifacts That Can Be Extracted - https://leetcode.com/problems/count-artifacts-that-can-be-extracted/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2201_CountArtifactsThatCanBeExtractedTest {

    private final Solution2201_CountArtifactsThatCanBeExtracted solution = new Solution2201_CountArtifactsThatCanBeExtracted();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, artifacts = [[0,0,0,0],[0,1,1,1]], dig = [[0,0],[0,1]]
        // Output: 1
        int n = 2;
        int[][] artifacts = new int[][]{{0, 0, 0, 0}, {0, 1, 1, 1}};
        int[][] dig = new int[][]{{0, 0}, {0, 1}};
        int expected = 1;

        int actual = solution.digArtifacts(n, artifacts, dig);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, artifacts = [[0,0,0,0],[0,1,1,1]], dig = [[0,0],[0,1],[1,1]]
        // Output: 2
        int n = 2;
        int[][] artifacts = new int[][]{{0, 0, 0, 0}, {0, 1, 1, 1}};
        int[][] dig = new int[][]{{0, 0}, {0, 1}, {1, 1}};
        int expected = 2;

        int actual = solution.digArtifacts(n, artifacts, dig);

        assertEquals(expected, actual);
    }
}
