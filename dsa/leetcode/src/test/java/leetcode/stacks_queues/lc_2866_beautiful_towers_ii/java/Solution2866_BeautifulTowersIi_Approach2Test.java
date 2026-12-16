package leetcode.stacks_queues.lc_2866_beautiful_towers_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2866_BeautifulTowersIi_Approach2}.
 * Problem: Beautiful Towers II - https://leetcode.com/problems/beautiful-towers-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2866_BeautifulTowersIi_Approach2Test {

    private final Solution2866_BeautifulTowersIi_Approach2 solution = new Solution2866_BeautifulTowersIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  maxHeights = [5,3,4,1,1]
        // Output: 13
        List<Integer> maxHeightsList = new ArrayList<>(List.of(5, 3, 4, 1, 1));
        long expected = 13L;

        long actual = solution.maximumSumOfHeights(maxHeightsList);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  maxHeights = [6,5,3,9,2,7]
        // Output: 22
        List<Integer> maxHeightsList = new ArrayList<>(List.of(6, 5, 3, 9, 2, 7));
        long expected = 22L;

        long actual = solution.maximumSumOfHeights(maxHeightsList);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  maxHeights = [3,2,5,5,2,3]
        // Output: 18
        List<Integer> maxHeightsList = new ArrayList<>(List.of(3, 2, 5, 5, 2, 3));
        long expected = 18L;

        long actual = solution.maximumSumOfHeights(maxHeightsList);

        assertEquals(expected, actual);
    }
}
