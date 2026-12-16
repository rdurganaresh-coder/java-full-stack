package leetcode.backtracking.lc_0756_pyramid_transition_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0756_PyramidTransitionMatrix_Approach2}.
 * Problem: Pyramid Transition Matrix - https://leetcode.com/problems/pyramid-transition-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0756_PyramidTransitionMatrix_Approach2Test {

    private final Solution0756_PyramidTransitionMatrix_Approach2 solution = new Solution0756_PyramidTransitionMatrix_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  bottom = "BCD", allowed = ["BCC","CDE","CEA","FFF"]
        // Output: true
        String bottom = "BCD";
        List<String> allowed = new ArrayList<>(List.of("BCC", "CDE", "CEA", "FFF"));
        boolean expected = true;

        boolean actual = solution.pyramidTransition(bottom, allowed);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  bottom = "AAAA", allowed = ["AAB","AAC","BCD","BBE","DEF"]
        // Output: false
        String bottom = "AAAA";
        List<String> allowed = new ArrayList<>(List.of("AAB", "AAC", "BCD", "BBE", "DEF"));
        boolean expected = false;

        boolean actual = solution.pyramidTransition(bottom, allowed);

        assertEquals(expected, actual);
    }
}
