package leetcode.dp.lc_0920_number_of_music_playlists.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0920_NumberOfMusicPlaylists_Approach1}.
 * Problem: Number of Music Playlists - https://leetcode.com/problems/number-of-music-playlists/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0920_NumberOfMusicPlaylists_Approach1Test {

    private final Solution0920_NumberOfMusicPlaylists_Approach1 solution = new Solution0920_NumberOfMusicPlaylists_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, goal = 3, k = 1
        // Output: 6
        int n = 3;
        int goal = 3;
        int k = 1;
        int expected = 6;

        int actual = solution.numMusicPlaylists(n, goal, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, goal = 3, k = 0
        // Output: 6
        int n = 2;
        int goal = 3;
        int k = 0;
        int expected = 6;

        int actual = solution.numMusicPlaylists(n, goal, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2, goal = 3, k = 1
        // Output: 2
        int n = 2;
        int goal = 3;
        int k = 1;
        int expected = 2;

        int actual = solution.numMusicPlaylists(n, goal, k);

        assertEquals(expected, actual);
    }
}
