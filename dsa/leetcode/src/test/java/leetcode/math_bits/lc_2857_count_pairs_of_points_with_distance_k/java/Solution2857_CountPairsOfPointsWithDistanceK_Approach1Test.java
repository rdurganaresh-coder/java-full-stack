package leetcode.math_bits.lc_2857_count_pairs_of_points_with_distance_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2857_CountPairsOfPointsWithDistanceK_Approach1}.
 * Problem: Count Pairs of Points With Distance k - https://leetcode.com/problems/count-pairs-of-points-with-distance-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2857_CountPairsOfPointsWithDistanceK_Approach1Test {

    private final Solution2857_CountPairsOfPointsWithDistanceK_Approach1 solution = new Solution2857_CountPairsOfPointsWithDistanceK_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  coordinates = [[1,2],[4,2],[1,3],[5,2]], k = 5
        // Output: 2
        List<List<Integer>> coordinates = new ArrayList<>(List.of(List.of(1, 2), List.of(4, 2), List.of(1, 3), List.of(5, 2)));
        int k = 5;
        int expected = 2;

        int actual = solution.countPairs(coordinates, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  coordinates = [[1,3],[1,3],[1,3],[1,3],[1,3]], k = 0
        // Output: 10
        List<List<Integer>> coordinates = new ArrayList<>(List.of(List.of(1, 3), List.of(1, 3), List.of(1, 3), List.of(1, 3), List.of(1, 3)));
        int k = 0;
        int expected = 10;

        int actual = solution.countPairs(coordinates, k);

        assertEquals(expected, actual);
    }
}
