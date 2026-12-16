package leetcode.strings.lc_2446_determine_if_two_events_have_conflict.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2446_DetermineIfTwoEventsHaveConflict_Approach2}.
 * Problem: Determine if Two Events Have Conflict - https://leetcode.com/problems/determine-if-two-events-have-conflict/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2446_DetermineIfTwoEventsHaveConflict_Approach2Test {

    private final Solution2446_DetermineIfTwoEventsHaveConflict_Approach2 solution = new Solution2446_DetermineIfTwoEventsHaveConflict_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  event1 = ["01:15","02:00"], event2 = ["02:00","03:00"]
        // Output: true
        String[] event1 = new String[]{"01:15", "02:00"};
        String[] event2 = new String[]{"02:00", "03:00"};
        boolean expected = true;

        boolean actual = solution.haveConflict(event1, event2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  event1 = ["01:00","02:00"], event2 = ["01:20","03:00"]
        // Output: true
        String[] event1 = new String[]{"01:00", "02:00"};
        String[] event2 = new String[]{"01:20", "03:00"};
        boolean expected = true;

        boolean actual = solution.haveConflict(event1, event2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  event1 = ["10:00","11:00"], event2 = ["14:00","15:00"]
        // Output: false
        String[] event1 = new String[]{"10:00", "11:00"};
        String[] event2 = new String[]{"14:00", "15:00"};
        boolean expected = false;

        boolean actual = solution.haveConflict(event1, event2);

        assertEquals(expected, actual);
    }
}
