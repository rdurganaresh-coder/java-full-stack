package leetcode.arrays.lc_1010_pairs_of_songs_with_total_durations_divisible_by_60.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60}.
 * Problem: Pairs of Songs With Total Durations Divisible by 60 - https://leetcode.com/problems/pairs-of-songs-with-total-durations-divisible-by-60/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60Test {

    private final Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60 solution = new Solution1010_PairsOfSongsWithTotalDurationsDivisibleBy60();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  time = [30,20,150,100,40]
        // Output: 3
        int[] time = new int[]{30, 20, 150, 100, 40};
        int expected = 3;

        int actual = solution.numPairsDivisibleBy60(time);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  time = [60,60,60]
        // Output: 3
        int[] time = new int[]{60, 60, 60};
        int expected = 3;

        int actual = solution.numPairsDivisibleBy60(time);

        assertEquals(expected, actual);
    }
}
