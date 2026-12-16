package leetcode.strings.lc_3168_minimum_number_of_chairs_in_a_waiting_room.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3168_MinimumNumberOfChairsInAWaitingRoom}.
 * Problem: Minimum Number of Chairs in a Waiting Room - https://leetcode.com/problems/minimum-number-of-chairs-in-a-waiting-room/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3168_MinimumNumberOfChairsInAWaitingRoomTest {

    private final Solution3168_MinimumNumberOfChairsInAWaitingRoom solution = new Solution3168_MinimumNumberOfChairsInAWaitingRoom();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "EEEEEEE"
        // Output: 7
        String s = "EEEEEEE";
        int expected = 7;

        int actual = solution.minimumChairs(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "ELELEEL"
        // Output: 2
        String s = "ELELEEL";
        int expected = 2;

        int actual = solution.minimumChairs(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "ELEELEELLL"
        // Output: 3
        String s = "ELEELEELLL";
        int expected = 3;

        int actual = solution.minimumChairs(s);

        assertEquals(expected, actual);
    }
}
