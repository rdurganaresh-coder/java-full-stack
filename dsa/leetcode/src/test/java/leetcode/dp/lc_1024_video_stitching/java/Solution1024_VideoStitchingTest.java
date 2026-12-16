package leetcode.dp.lc_1024_video_stitching.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1024_VideoStitching}.
 * Problem: Video Stitching - https://leetcode.com/problems/video-stitching/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1024_VideoStitchingTest {

    private final Solution1024_VideoStitching solution = new Solution1024_VideoStitching();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  clips = [[0,2],[4,6],[8,10],[1,9],[1,5],[5,9]], time = 10
        // Output: 3
        int[][] clips = new int[][]{{0, 2}, {4, 6}, {8, 10}, {1, 9}, {1, 5}, {5, 9}};
        int time = 10;
        int expected = 3;

        int actual = solution.videoStitching(clips, time);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  clips = [[0,1],[1,2]], time = 5
        // Output: -1
        int[][] clips = new int[][]{{0, 1}, {1, 2}};
        int time = 5;
        int expected = -1;

        int actual = solution.videoStitching(clips, time);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  clips = [[0,1],[6,8],[0,2],[5,6],[0,4],[0,3],[6,7],[1,3],[4,7],[1,4],[2,5],[2,6],[3,4],[4,5],[5,7],[6,9]], time = 9
        // Output: 3
        int[][] clips = new int[][]{{0, 1}, {6, 8}, {0, 2}, {5, 6}, {0, 4}, {0, 3}, {6, 7}, {1, 3}, {4, 7}, {1, 4}, {2, 5}, {2, 6}, {3, 4}, {4, 5}, {5, 7}, {6, 9}};
        int time = 9;
        int expected = 3;

        int actual = solution.videoStitching(clips, time);

        assertEquals(expected, actual);
    }
}
