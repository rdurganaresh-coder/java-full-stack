package leetcode.trees.lc_1964_find_the_longest_valid_obstacle_course_at_each_position.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1964_FindTheLongestValidObstacleCourseAtEachPosition}.
 * Problem: Find the Longest Valid Obstacle Course at Each Position - https://leetcode.com/problems/find-the-longest-valid-obstacle-course-at-each-position/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1964_FindTheLongestValidObstacleCourseAtEachPositionTest {

    private final Solution1964_FindTheLongestValidObstacleCourseAtEachPosition solution = new Solution1964_FindTheLongestValidObstacleCourseAtEachPosition();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  obstacles = [1,2,3,2]
        // Output: [1,2,3,3]
        int[] obstacles = new int[]{1, 2, 3, 2};
        int[] expected = new int[]{1, 2, 3, 3};

        int[] actual = solution.longestObstacleCourseAtEachPosition(obstacles);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  obstacles = [2,2,1]
        // Output: [1,2,1]
        int[] obstacles = new int[]{2, 2, 1};
        int[] expected = new int[]{1, 2, 1};

        int[] actual = solution.longestObstacleCourseAtEachPosition(obstacles);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  obstacles = [3,1,5,6,4,2]
        // Output: [1,1,2,3,2,2]
        int[] obstacles = new int[]{3, 1, 5, 6, 4, 2};
        int[] expected = new int[]{1, 1, 2, 3, 2, 2};

        int[] actual = solution.longestObstacleCourseAtEachPosition(obstacles);

        assertArrayEquals(expected, actual);
    }
}
