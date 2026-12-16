package leetcode.matrix.lc_2545_sort_the_students_by_their_kth_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2545_SortTheStudentsByTheirKthScore}.
 * Problem: Sort the Students by Their Kth Score - https://leetcode.com/problems/sort-the-students-by-their-kth-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2545_SortTheStudentsByTheirKthScoreTest {

    private final Solution2545_SortTheStudentsByTheirKthScore solution = new Solution2545_SortTheStudentsByTheirKthScore();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  score = [[10,6,9,1],[7,5,11,2],[4,8,3,15]], k = 2
        // Output: [[7,5,11,2],[10,6,9,1],[4,8,3,15]]
        int[][] score = new int[][]{{10, 6, 9, 1}, {7, 5, 11, 2}, {4, 8, 3, 15}};
        int k = 2;
        int[][] expected = new int[][]{{7, 5, 11, 2}, {10, 6, 9, 1}, {4, 8, 3, 15}};

        int[][] actual = solution.sortTheStudents(score, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  score = [[3,4],[5,6]], k = 0
        // Output: [[5,6],[3,4]]
        int[][] score = new int[][]{{3, 4}, {5, 6}};
        int k = 0;
        int[][] expected = new int[][]{{5, 6}, {3, 4}};

        int[][] actual = solution.sortTheStudents(score, k);

        assertArrayEquals(expected, actual);
    }
}
