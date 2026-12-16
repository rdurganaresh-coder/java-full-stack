package leetcode.heaps.lc_1942_the_number_of_the_smallest_unoccupied_chair.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2}.
 * Problem: The Number of the Smallest Unoccupied Chair - https://leetcode.com/problems/the-number-of-the-smallest-unoccupied-chair/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2Test {

    private final Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2 solution = new Solution1942_TheNumberOfTheSmallestUnoccupiedChair_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  times = [[1,4],[2,3],[4,6]], targetFriend = 1
        // Output: 1
        int[][] times = new int[][]{{1, 4}, {2, 3}, {4, 6}};
        int targetFriend = 1;
        int expected = 1;

        int actual = solution.smallestChair(times, targetFriend);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  times = [[3,10],[1,5],[2,6]], targetFriend = 0
        // Output: 2
        int[][] times = new int[][]{{3, 10}, {1, 5}, {2, 6}};
        int targetFriend = 0;
        int expected = 2;

        int actual = solution.smallestChair(times, targetFriend);

        assertEquals(expected, actual);
    }
}
