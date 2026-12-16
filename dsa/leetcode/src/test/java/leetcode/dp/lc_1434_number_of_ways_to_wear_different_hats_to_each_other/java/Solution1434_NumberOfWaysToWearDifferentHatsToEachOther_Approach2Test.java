package leetcode.dp.lc_1434_number_of_ways_to_wear_different_hats_to_each_other.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2}.
 * Problem: Number of Ways to Wear Different Hats to Each Other - https://leetcode.com/problems/number-of-ways-to-wear-different-hats-to-each-other/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2Test {

    private final Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2 solution = new Solution1434_NumberOfWaysToWearDifferentHatsToEachOther_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  hats = [[3,4],[4,5],[5]]
        // Output: 1
        List<List<Integer>> hats = new ArrayList<>(List.of(List.of(3, 4), List.of(4, 5), List.of(5)));
        int expected = 1;

        int actual = solution.numberWays(hats);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  hats = [[3,5,1],[3,5]]
        // Output: 4
        List<List<Integer>> hats = new ArrayList<>(List.of(List.of(3, 5, 1), List.of(3, 5)));
        int expected = 4;

        int actual = solution.numberWays(hats);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  hats = [[1,2,3,4],[1,2,3,4],[1,2,3,4],[1,2,3,4]]
        // Output: 24
        List<List<Integer>> hats = new ArrayList<>(List.of(List.of(1, 2, 3, 4), List.of(1, 2, 3, 4), List.of(1, 2, 3, 4), List.of(1, 2, 3, 4)));
        int expected = 24;

        int actual = solution.numberWays(hats);

        assertEquals(expected, actual);
    }
}
