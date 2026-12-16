package leetcode.arrays.lc_1560_most_visited_sector_in_a_circular_track.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1560_MostVisitedSectorInACircularTrack_Approach1}.
 * Problem: Most Visited Sector in a Circular Track - https://leetcode.com/problems/most-visited-sector-in-a-circular-track/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1560_MostVisitedSectorInACircularTrack_Approach1Test {

    private final Solution1560_MostVisitedSectorInACircularTrack_Approach1 solution = new Solution1560_MostVisitedSectorInACircularTrack_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, rounds = [1,3,1,2]
        // Output: [1,2]
        int n = 4;
        int[] rounds = new int[]{1, 3, 1, 2};
        List<Integer> expected = List.of(1, 2);

        List<Integer> actual = solution.mostVisited(n, rounds);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, rounds = [2,1,2,1,2,1,2,1,2]
        // Output: [2]
        int n = 2;
        int[] rounds = new int[]{2, 1, 2, 1, 2, 1, 2, 1, 2};
        List<Integer> expected = List.of(2);

        List<Integer> actual = solution.mostVisited(n, rounds);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 7, rounds = [1,3,5,7]
        // Output: [1,2,3,4,5,6,7]
        int n = 7;
        int[] rounds = new int[]{1, 3, 5, 7};
        List<Integer> expected = List.of(1, 2, 3, 4, 5, 6, 7);

        List<Integer> actual = solution.mostVisited(n, rounds);

        assertEquals(expected, actual);
    }
}
