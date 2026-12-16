package leetcode.arrays.lc_1311_get_watched_videos_by_your_friends.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1311_GetWatchedVideosByYourFriends_Approach1}.
 * Problem: Get Watched Videos by Your Friends - https://leetcode.com/problems/get-watched-videos-by-your-friends/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1311_GetWatchedVideosByYourFriends_Approach1Test {

    private final Solution1311_GetWatchedVideosByYourFriends_Approach1 solution = new Solution1311_GetWatchedVideosByYourFriends_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  watchedVideos = [["A","B"],["C"],["B","C"],["D"]], friends = [[1,2],[0,3],[0,3],[1,2]], id = 0, level = 1
        // Output: ["B","C"]
        List<List<String>> watchedVideos = new ArrayList<>(List.of(List.of("A", "B"), List.of("C"), List.of("B", "C"), List.of("D")));
        int[][] friends = new int[][]{{1, 2}, {0, 3}, {0, 3}, {1, 2}};
        int id = 0;
        int level = 1;
        List<String> expected = List.of("B", "C");

        List<String> actual = solution.watchedVideosByFriends(watchedVideos, friends, id, level);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  watchedVideos = [["A","B"],["C"],["B","C"],["D"]], friends = [[1,2],[0,3],[0,3],[1,2]], id = 0, level = 2
        // Output: ["D"]
        List<List<String>> watchedVideos = new ArrayList<>(List.of(List.of("A", "B"), List.of("C"), List.of("B", "C"), List.of("D")));
        int[][] friends = new int[][]{{1, 2}, {0, 3}, {0, 3}, {1, 2}};
        int id = 0;
        int level = 2;
        List<String> expected = List.of("D");

        List<String> actual = solution.watchedVideosByFriends(watchedVideos, friends, id, level);

        assertEquals(expected, actual);
    }
}
