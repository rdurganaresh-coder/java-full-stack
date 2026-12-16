package leetcode.design.lc_2363_merge_similar_items.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2363_MergeSimilarItems}.
 * Problem: Merge Similar Items - https://leetcode.com/problems/merge-similar-items/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2363_MergeSimilarItemsTest {

    private final Solution2363_MergeSimilarItems solution = new Solution2363_MergeSimilarItems();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  items1 = [[1,1],[4,5],[3,8]], items2 = [[3,1],[1,5]]
        // Output: [[1,6],[3,9],[4,5]]
        int[][] items1 = new int[][]{{1, 1}, {4, 5}, {3, 8}};
        int[][] items2 = new int[][]{{3, 1}, {1, 5}};
        List<List<Integer>> expected = List.of(List.of(1, 6), List.of(3, 9), List.of(4, 5));

        List<List<Integer>> actual = solution.mergeSimilarItems(items1, items2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  items1 = [[1,1],[3,2],[2,3]], items2 = [[2,1],[3,2],[1,3]]
        // Output: [[1,4],[2,4],[3,4]]
        int[][] items1 = new int[][]{{1, 1}, {3, 2}, {2, 3}};
        int[][] items2 = new int[][]{{2, 1}, {3, 2}, {1, 3}};
        List<List<Integer>> expected = List.of(List.of(1, 4), List.of(2, 4), List.of(3, 4));

        List<List<Integer>> actual = solution.mergeSimilarItems(items1, items2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  items1 = [[1,3],[2,2]], items2 = [[7,1],[2,2],[1,4]]
        // Output: [[1,7],[2,4],[7,1]]
        int[][] items1 = new int[][]{{1, 3}, {2, 2}};
        int[][] items2 = new int[][]{{7, 1}, {2, 2}, {1, 4}};
        List<List<Integer>> expected = List.of(List.of(1, 7), List.of(2, 4), List.of(7, 1));

        List<List<Integer>> actual = solution.mergeSimilarItems(items1, items2);

        assertEquals(expected, actual);
    }
}
