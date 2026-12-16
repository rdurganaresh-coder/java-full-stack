package leetcode.arrays.lc_3386_button_with_longest_push_time.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3386_ButtonWithLongestPushTime}.
 * Problem: Button with Longest Push Time - https://leetcode.com/problems/button-with-longest-push-time/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3386_ButtonWithLongestPushTimeTest {

    private final Solution3386_ButtonWithLongestPushTime solution = new Solution3386_ButtonWithLongestPushTime();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  events = [[1,2],[2,5],[3,9],[1,15]]
        // Output: 1
        int[][] events = new int[][]{{1, 2}, {2, 5}, {3, 9}, {1, 15}};
        int expected = 1;

        int actual = solution.buttonWithLongestTime(events);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  events = [[10,5],[1,7]]
        // Output: 10
        int[][] events = new int[][]{{10, 5}, {1, 7}};
        int expected = 10;

        int actual = solution.buttonWithLongestTime(events);

        assertEquals(expected, actual);
    }
}
