package leetcode.dp.lc_1301_number_of_paths_with_max_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1301_NumberOfPathsWithMaxScore_Approach3}.
 * Problem: Number of Paths with Max Score - https://leetcode.com/problems/number-of-paths-with-max-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1301_NumberOfPathsWithMaxScore_Approach3Test {

    private final Solution1301_NumberOfPathsWithMaxScore_Approach3 solution = new Solution1301_NumberOfPathsWithMaxScore_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  board = ["E23","2X2","12S"]
        // Output: [7,1]
        List<String> board = new ArrayList<>(List.of("E23", "2X2", "12S"));
        int[] expected = new int[]{7, 1};

        int[] actual = solution.pathsWithMaxScore(board);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  board = ["E12","1X1","21S"]
        // Output: [4,2]
        List<String> board = new ArrayList<>(List.of("E12", "1X1", "21S"));
        int[] expected = new int[]{4, 2};

        int[] actual = solution.pathsWithMaxScore(board);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  board = ["E11","XXX","11S"]
        // Output: [0,0]
        List<String> board = new ArrayList<>(List.of("E11", "XXX", "11S"));
        int[] expected = new int[]{0, 0};

        int[] actual = solution.pathsWithMaxScore(board);

        assertArrayEquals(expected, actual);
    }
}
