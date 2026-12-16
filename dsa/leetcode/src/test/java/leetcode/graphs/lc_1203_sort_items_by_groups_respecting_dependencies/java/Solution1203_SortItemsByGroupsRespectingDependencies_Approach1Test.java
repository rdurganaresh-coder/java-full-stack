package leetcode.graphs.lc_1203_sort_items_by_groups_respecting_dependencies.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1203_SortItemsByGroupsRespectingDependencies_Approach1}.
 * Problem: Sort Items by Groups Respecting Dependencies - https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1203_SortItemsByGroupsRespectingDependencies_Approach1Test {

    private final Solution1203_SortItemsByGroupsRespectingDependencies_Approach1 solution = new Solution1203_SortItemsByGroupsRespectingDependencies_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3,6],[],[],[]]
        // Output: [6,3,4,1,5,2,0,7]
        int n = 8;
        int m = 2;
        int[] group = new int[]{-1, -1, 1, 0, 0, 1, 0, -1};
        List<List<Integer>> beforeItems = new ArrayList<>(List.of(List.of(), List.of(6), List.of(5), List.of(6), List.of(3, 6), List.of(), List.of(), List.of()));
        List<Integer> expected = List.of(6, 3, 4, 1, 5, 2, 0, 7);

        List<Integer> actual = solution.sortItems(n, m, group, beforeItems);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3],[],[4],[]]
        // Output: []
        int n = 8;
        int m = 2;
        int[] group = new int[]{-1, -1, 1, 0, 0, 1, 0, -1};
        List<List<Integer>> beforeItems = new ArrayList<>(List.of(List.of(), List.of(6), List.of(5), List.of(6), List.of(3), List.of(), List.of(4), List.of()));
        List<Integer> expected = List.of();

        List<Integer> actual = solution.sortItems(n, m, group, beforeItems);

        assertEquals(expected, actual);
    }
}
